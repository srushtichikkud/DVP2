package org.example;
import org.example.App;
import org.junit.Assert;
import org.junit.Test;

public class AppTest {
    @Test
    public void testAdd(){
        App app = new App();
        int reslut=app.add(2,3);
    }
}
