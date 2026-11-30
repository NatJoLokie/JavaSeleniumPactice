package testngTest;

import org.testng.annotations.Test;

public class TestNgPriority {


    @Test(priority = 1)
    public void dtest() {
        System.out.println("d-test");
    }

    @Test(priority = 2)
    public void atest() {
        System.out.println("a-test");
    }

    @Test(priority = 3)
    public void btest() {
        System.out.println("b-test");
    }

    @Test
    public void aatest() {
        System.out.println("aa-test");
    }


}
