package com.example.bfhl.service;

import com.example.bfhl.model.RequestModel;
import com.example.bfhl.model.ResponseModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApiService {

    public ResponseModel processRequest(RequestModel request) {
        List<String> numbers = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialChars = new ArrayList<>();

        int sum = 0;
        StringBuilder concat = new StringBuilder();

        for (String item : numbers) {
            if (item.matches("\\d+")) { // number
                int num = Integer.parseInt(item);
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
                sum += num;
            } else if (item.matches("[a-zA-Z]")) { // single alphabet
                alphabets.add(item.toUpperCase()); // convert to uppercase
                concat.append(item);
            } else { // special char
                specialChars.add(item);
            }
        }

        ResponseModel response = new ResponseModel();
        response.setIs_success(true);
        response.setUser_id("your_user_id");       // replace with actual
        response.setEmail("your_email@example.com"); // replace with actual
        response.setRoll_number("your_roll_number"); // replace with actual
        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialChars);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concat.toString());

        return response;
    }
}
