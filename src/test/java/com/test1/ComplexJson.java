package com.test1;

import com.test1.utility.Payload;
import com.test1.utility.ReUsableMethods;
import io.restassured.path.json.JsonPath;

public class ComplexJson {

    public static void main(String[] args) {

        JsonPath js = ReUsableMethods.rawToTJson(Payload.coursePrice());
        int count = js.getInt("courses.size()");
        System.out.println(count);

        int totalAmt = js.getInt("dashboard.purchaseAmount");
        System.out.println(totalAmt);

        String title = js.getString("courses[0].title");
        System.out.println(title);

        for (int i=0;i<count;i++){

            System.out.println(js.getString("courses["+i+"].title"));
            System.out.println(js.getInt("courses["+i+"].price"));

        }

        for (int i=0;i<count;i++){
            String titles = js.getString("courses["+i+"].title");
            if(titles.equals("RPA")){
                System.out.println(js.getString("courses["+i+"].copies"));
                break;
            }



        }

    }
}