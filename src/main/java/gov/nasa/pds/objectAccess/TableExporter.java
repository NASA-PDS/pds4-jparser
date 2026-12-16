// Copyright 2019, California Institute of Technology ("Caltech").
// U.S. Government sponsorship acknowledged.
//
// All rights reserved.
//
// Redistribution and use in source and binary forms, with or without
// modification, are permitted provided that the following conditions are met:
//
// * Redistributions of source code must retain the above copyright notice,
// this list of conditions and the following disclaimer.
// * Redistributions must reproduce the above copyright notice, this list of
// conditions and the following disclaimer in the documentation and/or other
// materials provided with the distribution.
// * Neither the name of Caltech nor its operating division, the Jet Propulsion
// Laboratory, nor the names of its contributors may be used to endorse or
// promote products derived from this software without specific prior written
// permission.
//
// THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
// AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
// IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
// ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
// LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
// CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
// SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
// INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
// CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
// ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
// POSSIBILITY OF SUCH DAMAGE.

package gov.nasa.pds.objectAccess;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import gov.nasa.arc.pds.xml.generated.FileAreaObservational;
import gov.nasa.arc.pds.xml.generated.TableDelimited;
import gov.nasa.pds.label.object.FieldDescription;
import gov.nasa.pds.objectAccess.table.AdapterFactory;
import gov.nasa.pds.objectAccess.table.TableAdapter;
import gov.nasa.pds.objectAccess.table.TableDelimitedAdapter;

/**
 * Defines methods for converting a table object to a desired export type.
 */
public class TableExporter extends ObjectExporter implements Exporter<Object> {
  private Charset decoder;
  private Charset encoder;
  private String exportType = "CSV";

  private static final Logger LOGGER = LoggerFactory.getLogger(TableExporter.class);
  private static final String US_ASCII = "US-ASCII";

  /**
   * Constructs a <code>TableExporter</code> instance. It parses the label object to get access to
   * the observational file area at index <code>fileAreaIndex</code>.
   * <p>
   * The default "US-ASCII" character set is used for both decoding and encoding the bytes. Use the
   * <code>setEncoder</code> and <code>setDecoder</code> methods to use a different character set.
   * </p>
   *
   * @param label the label file
   * @param fileAreaIndex the index of the observational file area to be used by this exporter
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  TableExporter(File label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    this(label.toURI().toURL(), fileAreaIndex);
  }

  /**
   * Constructs a <code>TableExporter</code> instance. It parses the label object to get access to
   * the observational file area at index <code>fileAreaIndex</code>.
   * <p>
   * The default "US-ASCII" character set is used for both decoding and encoding the bytes. Use the
   * <code>setEncoder</code> and <code>setDecoder</code> methods to use a different character set.
   * </p>
   * 
   * @param label the label file
   * @param fileAreaIndex the index of the observational file area to be used by this exporter
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  TableExporter(URL label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    super(label, fileAreaIndex);
    setDecoder(US_ASCII);
    setEncoder(US_ASCII);
  }

  /**
   * Constructs an instance of <code>TableExporter</code>.
   * 
   * <p>
   * The default "US-ASCII" character set is used for both decoding and encoding the bytes. Use the
   * <code>setEncoder</code> and <code>setDecoder</code> methods to use a different character set.
   * </p>
   * 
   * @param fileArea the observational file area to be used by this exporter
   * @param provider the object provider that points to the location of the data to export
   * @throws IOException
   */
  TableExporter(FileAreaObservational fileArea, ObjectProvider provider) throws IOException {
    super(fileArea, provider);
    setDecoder(US_ASCII);
    setEncoder(US_ASCII);
  }

  /**
   * Gets the fields of a given table object.
   * 
   * @param object the table object
   * @return an array of field descriptions for the table
   */
  public FieldDescription[] getTableFields(Object object) throws InvalidTableException {
    return AdapterFactory.INSTANCE.getTableAdapter(object).getFields();
  }

  /**
   * Converts the table object into the desired export type. The valid table objects are
   * <code>TableCharacter</code>, <code>TableBinary</code> and <code>TableDelimited</code>.
   * 
   * @param object the table object to convert
   * @param outputStream the output stream for the output file
   * @throws IOException If an I/O error occurs
   * @throws CsvValidationException
   * @throws MissingDataException
   */
  @Override
  public void convert(Object object, OutputStream outputStream)
      throws IOException, InvalidTableException, CsvValidationException {
    URL dataFile =
        new URL(getObjectProvider().getRoot(), getObservationalFileArea().getFile().getFileName());
    Writer writer = new BufferedWriter(new OutputStreamWriter(outputStream, getEncoder()));

    if (getExportType().equals("CSV")) {
      exportToCSV(dataFile, writer, object);
    }
  }

  /**
   * Converts the table object at the given <code>objectIndex</code> into the desired export type.
   *
   * @param outputStream the output stream for the output file
   * @param objectIndex the index of the input table object
   * 
   * @throws IOException If an I/O error occurs
   * @throws CsvValidationException
   * @throws MissingDataException
   */
  @Override
  public void convert(OutputStream outputStream, int objectIndex)
      throws IOException, InvalidTableException, CsvValidationException {
    List<Object> list = getObjectProvider().getTableObjects(getObservationalFileArea());
    convert(list.get(objectIndex), outputStream);
  }

  /**
   * Gets the desired export type.
   * 
   * @return the export type
   */
  public String getExportType() {
    return this.exportType;
  }

  /**
   * Sets the desired export (output) type. Currently, "CSV" is the only supported type.
   * 
   * @param exportType the export type
   */
  @Override
  public void setExportType(String exportType) {
    this.exportType = exportType;
  }

  /**
   * Sets a character set to use for decoding the bytes.
   * 
   * @param charsetName the name of a character set
   * @throws UnsupportedCharsetException If name is not valid
   */
  public void setDecoder(String charsetName) {
    try {
      decoder = Charset.forName(charsetName);
    } catch (UnsupportedCharsetException ex) {
      String msg = "The character set name is not a legal name.";
      LOGGER.error(msg, ex);
      throw new UnsupportedCharsetException(msg);
    }
  }

  /**
   * Returns the <code>Charset</code> to use for decoding the bytes.
   * 
   * @return a character set
   */
  public Charset getDecoder() {
    return this.decoder;
  }

  /**
   * Sets a character set to use for encoding the bytes.
   * 
   * @param charsetName the name of a character set
   * @throws UnsupportedCharsetException If name is not valid
   */
  public void setEncoder(String charsetName) {
    try {
      this.encoder = Charset.forName(charsetName);
    } catch (UnsupportedCharsetException ex) {
      String msg = "The character set name is not a legal name.";
      LOGGER.error(msg, ex);
      throw new UnsupportedCharsetException(msg);
    }
  }

  /**
   * Returns the <code>Charset</code> to use for encoding the bytes.
   * 
   * @return a character set
   */
  public Charset getEncoder() {
    return this.encoder;
  }

  /*
   * Exports a table object into a CSV file.
   */
  private void exportToCSV(URL dataFile, Writer writer, Object table)
      throws FileNotFoundException, IOException, InvalidTableException, CsvValidationException {
    if (table instanceof TableDelimited) {
      exportDelimitedTableToCSV(dataFile, writer, (TableDelimited) table, getDecoder());
    } else {
      exportFixedWidthTableToCSV(dataFile, writer, table, getDecoder());
    }
  }

  private void exportFixedWidthTableToCSV(URL dataFile, Writer writer, Object table,
      Charset decoder) throws IOException, InvalidTableException {
    TableAdapter adapter = AdapterFactory.INSTANCE.getTableAdapter(table);
    FieldDescription[] fields = adapter.getFields();

    try {
      // Get csv writer
      CSVWriter csvWriter = new CSVWriter(writer);
      ByteWiseFileAccessor fileAccessor = new ByteWiseFileAccessor(dataFile, adapter.getOffset(),
          adapter.getRecordLength(), adapter.getRecordCount());

      // Read column headers
      csvWriter.writeNext(getColumnHeaders(fields));

      // Go through the records and read the value of each field.
      for (long i = 1; i <= adapter.getRecordCount(); i++) {
        String[] data = readColumnData(fields, i, adapter.getRecordLength(), fileAccessor, decoder);
        csvWriter.writeNext(data);
      }

      fileAccessor.close();
      csvWriter.flush();
      csvWriter.close();
    } catch (FileNotFoundException ex) {
      LOGGER.error(
          "The data file does not exist or for some other reason cannot be opened for reading.",
          ex);
      throw ex;
    } catch (IOException ex) {
      LOGGER.error("I/O error.", ex);
      throw ex;
    } catch (InvalidTableException ex) {
      LOGGER.error("Invalid table read", ex);
      throw ex;
    }
  }

  /*
   * Exports a delimited table object into a CSV file.
   */
  private void exportDelimitedTableToCSV(URL dataFile, Writer writer, TableDelimited table,
      Charset charset)
      throws FileNotFoundException, IOException, InvalidTableException, CsvValidationException {
    TableAdapter adapter = AdapterFactory.INSTANCE.getTableAdapter(table);
    long records = table.getRecords().longValue();
    long tableOffset = table.getOffset().getValue().longValueExact();
    InputStream is = null;
    try {
      CSVWriter csvWriter = new CSVWriter(writer);

      // Get column headers
      csvWriter.writeNext(getColumnHeaders(adapter.getFields()));

      // Read column data
      is = dataFile.openStream();
      is.skip(tableOffset);
      BufferedReader buffer = new BufferedReader(new InputStreamReader(is, charset));
      CSVParser parser = new CSVParserBuilder()
          .withSeparator(((TableDelimitedAdapter) adapter).getFieldDelimiter()).build();
      CSVReader reader = new CSVReaderBuilder(buffer).withCSVParser(parser).build();

      for (long i = 0; i < records; i++) {
        String[] line = reader.readNext();
        csvWriter.writeNext(line);
      }

      csvWriter.flush();
      csvWriter.close();
      reader.close();
    } catch (FileNotFoundException ex) {
      LOGGER.error(
          "The data file does not exist or for some other reason cannot be opened for reading.",
          ex);
      throw ex;
    } catch (IOException ex) {
      LOGGER.error("I/O error.", ex);
      throw ex;
    } finally {
      IOUtils.closeQuietly(is);
    }
  }

  /*
   * Gets column headers.
   */
  private String[] getColumnHeaders(FieldDescription[] fields) {
    List<String> headers = new ArrayList<>();

    for (FieldDescription field : fields) {
      headers.add(field.getName());
    }

    return headers.toArray(new String[headers.size()]);
  }

  /*
   * Reads column data
   */
  private String[] readColumnData(FieldDescription[] fields, long recordNum, int recordLength,
      ByteWiseFileAccessor fileAccessor, Charset charset) {

    List<String> data = new ArrayList<>();
    byte[] bytes = fileAccessor.readRecordBytes(recordNum, 0, recordLength);

    for (FieldDescription field : fields) {
      String value = field.getType().getAdapter().getString(bytes, field.getOffset(),
          field.getLength(), field.getStartBit(), field.getStopBit(), charset);
      data.add(value);
    }

    return data.toArray(new String[data.size()]);
  }
}
