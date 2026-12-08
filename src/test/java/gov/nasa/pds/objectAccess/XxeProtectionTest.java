package gov.nasa.pds.objectAccess;

import static org.testng.Assert.assertFalse;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.testng.annotations.Test;
import gov.nasa.arc.pds.xml.generated.ProductObservational;

/**
 * Verifies that labels cannot use external entities to read local files.
 */
public class XxeProtectionTest {

  private static final String SECRET = "XXE_SECRET_MARKER_12345";

  @Test
  public void testExternalEntityIsNotResolved() throws IOException {
    Path dir = Files.createTempDirectory("xxe-test");
    Path secret = dir.resolve("secret.txt");
    Files.write(secret, SECRET.getBytes(StandardCharsets.UTF_8));

    String label = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
        + "<!DOCTYPE Product_Observational [<!ENTITY xxe SYSTEM \"" + secret.toUri() + "\">]>\n"
        + "<Product_Observational xmlns=\"http://pds.nasa.gov/pds4/pds/v1\">\n"
        + "  <Identification_Area>\n"
        + "    <logical_identifier>urn:nasa:pds:test:&xxe;</logical_identifier>\n"
        + "    <version_id>1.0</version_id>\n"
        + "    <title>&xxe;</title>\n"
        + "  </Identification_Area>\n"
        + "</Product_Observational>\n";
    Path labelFile = dir.resolve("label.xml");
    Files.write(labelFile, label.getBytes(StandardCharsets.UTF_8));

    try {
      ObjectAccess access = new ObjectAccess(dir.toFile());
      String content;
      try {
        ProductObservational product =
            access.getProduct(new File(labelFile.toString()), ProductObservational.class);
        content = String.valueOf(product.getIdentificationArea().getTitle())
            + product.getIdentificationArea().getLogicalIdentifier();
      } catch (ParseException e) {
        // Rejecting the label is acceptable; the entity must simply not be resolved.
        content = "";
      }
      assertFalse(content.contains(SECRET), "External entity content must not be resolved");
    } catch (java.net.URISyntaxException e) {
      throw new IOException(e);
    } finally {
      Files.deleteIfExists(labelFile);
      Files.deleteIfExists(secret);
      Files.deleteIfExists(dir);
    }
  }
}
