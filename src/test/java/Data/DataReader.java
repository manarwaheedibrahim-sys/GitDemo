package Data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class DataReader {
    public List<HashMap<String, String>> getJsonDataToMap() throws IOException { // rede json to string
       String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "//src//test//java//Data//purchaseOrder.json")
         , StandardCharsets.UTF_8);


     // String to hashmap - jackson databind

        ObjectMapper mapper= new ObjectMapper();

        // convert json string to hashmap
        // List<HashMap<String,String>> data = mapper.readValue شرح الجزء داه ليه انى بستخدم لست عشان اقدر ابعت اكتر من داتا فى ملف ال json
       //(jsonContent, new TypeReference<List<HashMap<String,String>>>(){}) -  new TypeReference دى عشان اعرف ال jackson انى عاوز احول ال json الى لست من نوع هاش ماب
         List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});

          return data;

    }
}
