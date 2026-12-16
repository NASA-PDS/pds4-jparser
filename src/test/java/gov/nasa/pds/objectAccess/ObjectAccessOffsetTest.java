package gov.nasa.pds.objectAccess;

import static org.testng.Assert.assertEquals;
import java.io.File;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import gov.nasa.arc.pds.xml.generated.Array;
import gov.nasa.arc.pds.xml.generated.Array1D;
import gov.nasa.arc.pds.xml.generated.Array2DImage;
import gov.nasa.arc.pds.xml.generated.Array3DImage;
import gov.nasa.arc.pds.xml.generated.Array3DSpectrum;
import gov.nasa.arc.pds.xml.generated.EncodedHeader;
import gov.nasa.arc.pds.xml.generated.Header;
import gov.nasa.arc.pds.xml.generated.ObjectLength;
import gov.nasa.arc.pds.xml.generated.Offset;
import gov.nasa.arc.pds.xml.generated.ParsableByteStream;
import gov.nasa.arc.pds.xml.generated.StreamText;
import gov.nasa.arc.pds.xml.generated.TableBinary;
import gov.nasa.arc.pds.xml.generated.TableCharacter;
import gov.nasa.arc.pds.xml.generated.TableDelimited;

/** Tests {@link ObjectAccess#getOffset(Object)} and {@link ObjectAccess#getObjectLength(Object)}. */
public class ObjectAccessOffsetTest {

  private static final long OFFSET = 1234L;

  private static Offset offset() {
    Offset o = new Offset();
    o.setValue(BigInteger.valueOf(OFFSET));
    return o;
  }

  @DataProvider(name = "OffsetObjects")
  public Object[][] offsetObjects() {
    StreamText streamText = new StreamText();
    streamText.setOffset(offset());
    Header header = new Header();
    header.setOffset(offset());
    EncodedHeader encodedHeader = new EncodedHeader();
    encodedHeader.setOffset(offset());
    TableCharacter tableCharacter = new TableCharacter();
    tableCharacter.setOffset(offset());
    TableBinary tableBinary = new TableBinary();
    tableBinary.setOffset(offset());
    TableDelimited tableDelimited = new TableDelimited();
    tableDelimited.setOffset(offset());
    Array array = new Array();
    array.setOffset(offset());
    ParsableByteStream parsable = new ParsableByteStream();
    parsable.setOffset(offset());
    // Subclasses of Array, which must resolve the same way as Array itself.
    Array2DImage array2dImage = new Array2DImage();
    array2dImage.setOffset(offset());
    Array3DImage array3dImage = new Array3DImage();
    array3dImage.setOffset(offset());
    Array3DSpectrum array3dSpectrum = new Array3DSpectrum();
    array3dSpectrum.setOffset(offset());
    Array1D array1d = new Array1D();
    array1d.setOffset(offset());
    return new Object[][] {{streamText}, {header}, {encodedHeader}, {tableCharacter},
        {tableBinary}, {tableDelimited}, {array}, {parsable}, {array2dImage}, {array3dImage},
        {array3dSpectrum}, {array1d}};
  }

  @Test(dataProvider = "OffsetObjects")
  public void testGetOffset(Object obj) throws MalformedURLException, URISyntaxException {
    ObjectAccess oa = new ObjectAccess(new File("."));
    assertEquals(oa.getOffset(obj), OFFSET);
  }

  @Test
  public void testGetOffsetUnsupportedType() throws MalformedURLException, URISyntaxException {
    ObjectAccess oa = new ObjectAccess(new File("."));
    assertEquals(oa.getOffset("not a PDS4 object"), -1L);
  }

  @Test
  public void testGetObjectLengthStreamText() throws MalformedURLException, URISyntaxException {
    ObjectLength length = new ObjectLength();
    length.setValue(BigInteger.valueOf(99));
    StreamText streamText = new StreamText();
    streamText.setObjectLength(length);
    ObjectAccess oa = new ObjectAccess(new File("."));
    assertEquals(oa.getObjectLength(streamText), 99L);
  }

  @Test
  public void testGetObjectLengthUnsupportedType() throws MalformedURLException, URISyntaxException {
    ObjectAccess oa = new ObjectAccess(new File("."));
    assertEquals(oa.getObjectLength(new Header()), -1L);
  }
}
