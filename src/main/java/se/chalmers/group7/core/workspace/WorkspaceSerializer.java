package se.chalmers.group7.core.workspace;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class WorkspaceSerializer {
  private static byte[] compress(byte[] data) throws IOException {
    ByteArrayOutputStream output = new ByteArrayOutputStream();

    try (GZIPOutputStream gzip = new GZIPOutputStream(output)) {
      gzip.write(data);
    }

    return output.toByteArray();
  }

  private static byte[] decompress(byte[] data) throws IOException {
    ByteArrayOutputStream output = new ByteArrayOutputStream();

    try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(data))) {

      gzip.transferTo(output);
    }

    return output.toByteArray();
  }

  public static byte[] serialize(WorkspaceData data) throws IOException {
    ObjectMapper mapper = new ObjectMapper();

    byte[] jsonBytes = mapper.writeValueAsBytes(data);

    return compress(jsonBytes);
  }

  public static WorkspaceData deserialize(byte[] compressedJson) throws IOException {
    ObjectMapper mapper = new ObjectMapper();
    WorkspaceData data = mapper.readValue(decompress(compressedJson), WorkspaceData.class);

    return data;
  }
}
