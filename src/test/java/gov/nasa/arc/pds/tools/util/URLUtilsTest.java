package gov.nasa.arc.pds.tools.util;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import org.testng.annotations.Test;

public class URLUtilsTest {

  @Test
  public void testAlternateCaseOfFileUrl() throws MalformedURLException {
    URL url = new URL("http://example.org/dir/file.xml");
    assertEquals(URLUtils.getAlternateCaseURL(url).toString(), "http://example.org/dir/FILE.XML");
  }

  @Test
  public void testAlternateCaseOfDirectoryUrlIsNull() throws MalformedURLException {
    // A URL ending in '/' has an empty file name and so no alternate-case form.
    assertNull(URLUtils.getAlternateCaseURL(new URL("http://example.org/dir/")));
  }

  @Test(expectedExceptions = SourceFileNotFoundException.class)
  public void testMissingSourceFile() {
    FileUtils.getFilesByPattern(new File("does-not-exist-" + System.nanoTime()), null, true);
  }
}
