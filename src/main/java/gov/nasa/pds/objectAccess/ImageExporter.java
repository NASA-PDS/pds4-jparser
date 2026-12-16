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

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import gov.nasa.arc.pds.xml.generated.Array;
import gov.nasa.arc.pds.xml.generated.DisciplineArea;
import gov.nasa.arc.pds.xml.generated.DisplaySettings;
import gov.nasa.arc.pds.xml.generated.FileAreaObservational;
import gov.nasa.arc.pds.xml.generated.LocalInternalReference;
import gov.nasa.arc.pds.xml.generated.ProductObservational;

/**
 * Super class for all image exporter types.
 *
 * @author mcayanan
 *
 */
public abstract class ImageExporter extends ObjectExporter {
  private List<DisplaySettings> displaySettings;

  /**
   * Constructor.
   *
   * @param label label file.
   * @param dataFile data file referenced by the given label
   *
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  public ImageExporter(File label, String dataFile) throws IOException, URISyntaxException, ParseException, LabelContentException {
    this(label.toURI().toURL(), dataFile);
  }

  /**
   * Constructor.
   *
   * @param label label file url.
   * @param dataFile data file referenced by the given label
   *
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  public ImageExporter(URL label, String dataFile) throws IOException, URISyntaxException, ParseException, LabelContentException {
    parseLabel(label, dataFile);
  }

  /**
   * Constructor.
   *
   * @param label label file.
   * @param fileAreaIndex The index of the File_Area_Observational element that contains the image
   *        to export.
   *
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  public ImageExporter(File label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    this(label.toURI().toURL(), fileAreaIndex);
  }

  /**
   * Constructor.
   *
   * @param label label file.
   * @param fileAreaIndex The index of the File_Area_Observational element that contains the image
   *        to export.
   *
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  public ImageExporter(URL label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    super(label, fileAreaIndex);
    if (this.displaySettings == null) {
      this.displaySettings = new ArrayList<>();
    }
  }

  /**
   * Constructor.
   *
   * @param fileArea The File_Area_Observational element containing the image to export.
   * @param provider The ObjectProvider associated with the image to export.
   *
   * @throws IOException
   */
  public ImageExporter(FileAreaObservational fileArea, ObjectProvider provider) throws IOException {
    super(fileArea, provider);
    this.displaySettings = new ArrayList<>();
  }

  @Override
  protected void parseLabel(File label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    parseLabel(label.toURI().toURL(), fileAreaIndex);
  }

  /**
   * Parse the label.
   *
   * @param label The label file.
   * @param fileAreaIndex The index of the File_Area_Observational element that contains the image
   *        to export.
   * 
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  @Override
  protected void parseLabel(URL label, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    parseLabel(label, "", fileAreaIndex);
  }

  /**
   * Parse the label.
   *
   * @param label The label file.
   * @param dataFile data file
   * 
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  protected void parseLabel(File label, String dataFile) throws IOException, URISyntaxException, ParseException, LabelContentException {
    parseLabel(label.toURI().toURL(), dataFile);
  }

  /**
   * Parse the label.
   *
   * @param label The label file.
   * @param dataFile The name of the data file of the File_Area_Observational element that contains
   *        the image to export.
   * 
   * @throws IOException if there is an error reading the label
   * @throws URISyntaxException if the label location is not a valid URI
   * @throws ParseException if the label cannot be parsed
   * @throws LabelContentException if the label lacks the requested content
   */
  protected void parseLabel(URL label, String dataFile) throws IOException, URISyntaxException, ParseException, LabelContentException {
    parseLabel(label, dataFile, -1);
  }

  private void parseLabel(URL label, String dataFile, int fileAreaIndex) throws IOException, URISyntaxException, ParseException, LabelContentException {
    boolean canRead = true;
    try {
      label.openStream().close();
    } catch (IOException io) {
      canRead = false;
    }
    if (!canRead) {
      String message = "Input file does not exist: " + label.toString();
      logger.error(message);
      throw new IOException(message);
    }
    URI labelUri = label.toURI().normalize();
    URL parentUrl = labelUri.getPath().endsWith("/") ? labelUri.resolve("..").toURL()
        : labelUri.resolve(".").toURL();
    setObjectProvider(new ObjectAccess(parentUrl));
    ProductObservational p = getObjectProvider().getProduct(label, ProductObservational.class);
    DisciplineArea disciplineArea = null;
    try {
      disciplineArea = p.getObservationArea().getDisciplineArea();
      if (disciplineArea != null) {
        for (Object object : disciplineArea.getAnies()) {
          if (object instanceof DisplaySettings) {
            this.displaySettings.add((DisplaySettings) object);
          }
        }
      }
    } catch (IndexOutOfBoundsException e) {
      String message = "Label has no such ObservationalArea";
      logger.error(message);
      throw new LabelContentException(message);
    }
    if (fileAreaIndex != -1) {
      try {
        setObservationalFileArea(p.getFileAreaObservationals().get(fileAreaIndex));
      } catch (IndexOutOfBoundsException e) {
        String message = "Label has no such ObservationalFileArea";
        logger.error(message);
        throw new LabelContentException(message);
      }
    } else {
      for (FileAreaObservational fao : p.getFileAreaObservationals()) {
        if (dataFile.equalsIgnoreCase(fao.getFile().getFileName())) {
          setObservationalFileArea(fao);
          break;
        }
      }
      if (getObservationalFileArea() == null) {
        String message =
            "Label has no such ObservationalFileArea with " + "data file name '" + dataFile + "'.";
        logger.error(message);
        throw new LabelContentException(message);
      }
    }
  }

  /**
   * Set the display settings.
   *
   * @param displaySettings A list of DisplaySettings.
   */
  public void setDisplaySettings(List<DisplaySettings> displaySettings) {
    this.displaySettings = displaySettings;
  }

  /**
   * Get the display settings associated with the given identifier.
   *
   * @param id The identifier to search.
   *
   * @return The display settings associated with the given identifier. Returns null if none was
   *         found.
   */
  public DisplaySettings getDisplaySettings(String id) {
    for (DisplaySettings ds : displaySettings) {
      if (ds.getLocalInternalReference() != null) {
        LocalInternalReference lir = ds.getLocalInternalReference();
        if (lir.getLocalIdentifierReferences() != null
            && lir.getLocalIdentifierReferences() instanceof Array) {
          Array array = (Array) lir.getLocalIdentifierReferences();
          if (id.equals(array.getLocalIdentifier())) {
            return ds;
          }
        }
      }
    }
    return null;
  }
}
