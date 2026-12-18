package se.chalmers.group7.viewport.workspace;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * serializes/deserializes workspace data.
 *
 * @see Workspace
 * @see WorkspaceData
 */
public class WorkspaceSerializer {
  /**
   * compresses byte data using gzip compression.
   *
   * @param data byte array of data to gzip compress.
   * @return compressed byte array.
   * @throws IOException
   */
  private static byte[] compress(byte[] data) throws IOException {
    ByteArrayOutputStream output = new ByteArrayOutputStream();

    try (GZIPOutputStream gzip = new GZIPOutputStream(output)) {
      gzip.write(data);
    }

    return output.toByteArray();
  }

  /**
   * decompresses byte data using gzip compression.
   *
   * @param data byte array of compressed data to gzip decompress.
   * @return decompressed byte array.
   * @throws IOException
   */
  private static byte[] decompress(byte[] data) throws IOException {
    ByteArrayOutputStream output = new ByteArrayOutputStream();

    try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(data))) {

      gzip.transferTo(output);
    }

    return output.toByteArray();
  }

  /**
   * serializes workspace data to a compressed byte array.
   *
   * @param data workspace data to serialize
   * @return the compressed byte array.
   * @throws IOException
   * @see WorkspaceData
   */
  public static byte[] serialize(WorkspaceData data) throws IOException {
    ObjectMapper mapper = new ObjectMapper();

    byte[] jsonBytes = mapper.writeValueAsBytes(data);

    return compress(jsonBytes);
  }

  /**
   * deserializes compressed byte array of json data to workspace data.
   *
   * @param compressedJson compressed json data.
   * @return the decompressed workspace data.
   * @throws IOException
   * @see WorkspaceData
   */
  public static WorkspaceData deserialize(byte[] compressedJson) throws IOException {
    ObjectMapper mapper =
        new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    // DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES makes it not fail if extra attributes are
    // present.
    // this makes it a *little* bit backwards compatible.

    WorkspaceData data = mapper.readValue(decompress(compressedJson), WorkspaceData.class);

    return data;
  }
}
