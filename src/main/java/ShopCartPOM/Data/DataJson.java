package ShopCartPOM.Data;

import org.apache.commons.io.FileUtils;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataJson {
    public List<HashMap<String, String>> getdata() throws IOException {
//        read JSon to String
        String value = FileUtils.readFileToString(new File("D:\\Selenium\\Project1\\src\\main\\java\\ShopCartPOM\\Data\\Data.Json"), StandardCharsets.UTF_8);

//        convert String to HashMap

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> Data = mapper.readValue(value, new TypeReference<>() {
        });
        return Data;
    }
}
