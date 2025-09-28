package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;

public class JsonUtils {
    private static final Logger log = LoggerFactory.getLogger(JsonUtils.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T getTestData(String filePath, Class<T>type) {
    try (InputStream stream = ResourceLoader.getResource(filePath)){
        return objectMapper.readValue(stream,type);
    }
    catch (Exception e){
        log.error("unable to read test data {} ", filePath, e);
    }
    return null;
    }

}
