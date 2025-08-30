package guru.springframework.spring6di.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.SQLOutput;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FauxControllerTest {
    @Autowired
    FauxController fauxController;


    @Test
    void getString() {
        String s = fauxController.getString();
        assert(s!=null);
        System.out.println(s);
    }
}