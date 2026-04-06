package sit707_tasks;

import static org.junit.Assert.*;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * @author Ankush Kumar
 * Student ID: 224808755
 */
public class DateUtilTest {
    
    // This will run ONCE at the very beginning - before any test
    @BeforeClass
    public static void displayStudentInfo() {
        System.out.println("=====================================");
        System.out.println("Name: Ankush Kumar");
        System.out.println("Student ID: 224808755");
        System.out.println("Submitted by: Ankush Kumar (224808755)");
        System.out.println("=====================================");
    }
    
    // ============ DAY CLASS D1: Day 1-28 ============
    @Test
    public void testDay1To28_Increment() {
        DateUtil date = new DateUtil(15, 6, 2023);
        date.increment();
        assertEquals(16, date.getDay());
        assertEquals(6, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("testDay1To28_Increment PASSED");
    }
    
    @Test
    public void testDay1To28_Decrement() {
        DateUtil date = new DateUtil(15, 6, 2023);
        date.decrement();
        assertEquals(14, date.getDay());
        assertEquals(6, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("testDay1To28_Decrement PASSED");
    }
    
    // ============ DAY CLASS D2: Day = 29 ============
    @Test(expected = RuntimeException.class)
    public void testDay29_FebNonLeapYear_Invalid() {
        DateUtil date = new DateUtil(29, 2, 2023);
        System.out.println("testDay29_FebNonLeapYear_Invalid PASSED (exception thrown)");
    }
    
    @Test
    public void testDay29_FebLeapYear_Valid() {
        DateUtil date = new DateUtil(29, 2, 2024);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(3, date.getMonth());
        assertEquals(2024, date.getYear());
        System.out.println("testDay29_FebLeapYear_Valid PASSED");
    }
    
    // ============ DAY CLASS D3: Day = 30 ============
    @Test
    public void testDay30_IncrementToNextMonth() {
        DateUtil date = new DateUtil(30, 4, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(5, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("testDay30_IncrementToNextMonth PASSED");
    }
    
    // ============ DAY CLASS D4: Day = 31 ============
    @Test
    public void testDay31_JanIncrement() {
        DateUtil date = new DateUtil(31, 1, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(2, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("testDay31_JanIncrement PASSED");
    }
    
    @Test
    public void testDay31_DecIncrementToNewYear() {
        DateUtil date = new DateUtil(31, 12, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(1, date.getMonth());
        assertEquals(2024, date.getYear());
        System.out.println("testDay31_DecIncrementToNewYear PASSED");
    }
    
    // ============ MONTH CLASS M1: 30-day months ============
    @Test
    public void test30DayMonth_Nov30Increment() {
        DateUtil date = new DateUtil(30, 11, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(12, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("test30DayMonth_Nov30Increment PASSED");
    }
    
    // ============ MONTH CLASS M2: 31-day months ============
    @Test
    public void test31DayMonth_Aug31Increment() {
        DateUtil date = new DateUtil(31, 8, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(9, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("test31DayMonth_Aug31Increment PASSED");
    }
    
    // ============ MONTH CLASS M3: February ============
    @Test
    public void testFeb_NonLeapYear_28Increment() {
        DateUtil date = new DateUtil(28, 2, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(3, date.getMonth());
        assertEquals(2023, date.getYear());
        System.out.println("testFeb_NonLeapYear_28Increment PASSED");
    }
    
    @Test
    public void testFeb_LeapYear_28Increment() {
        DateUtil date = new DateUtil(28, 2, 2024);
        date.increment();
        assertEquals(29, date.getDay());
        assertEquals(2, date.getMonth());
        assertEquals(2024, date.getYear());
        System.out.println("testFeb_LeapYear_28Increment PASSED");
    }
    
    // ============ YEAR CLASS Y1: Leap Year ============
    @Test
    public void testLeapYear_2024() {
        DateUtil date = new DateUtil(28, 2, 2024);
        date.increment();
        assertEquals(29, date.getDay());
        System.out.println("testLeapYear_2024 PASSED");
    }
    
    // ============ YEAR CLASS Y2: Non-Leap Year ============
    @Test
    public void testNonLeapYear_2023() {
        DateUtil date = new DateUtil(28, 2, 2023);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(3, date.getMonth());
        System.out.println("testNonLeapYear_2023 PASSED");
    }
    
    // ============ BOUNDARY TESTS ============
    @Test
    public void testBoundary_Year1700() {
        DateUtil date = new DateUtil(1, 1, 1700);
        date.increment();
        assertEquals(2, date.getDay());
        System.out.println("testBoundary_Year1700 PASSED");
    }
    
    @Test
    public void testBoundary_Year2024_Dec31() {
        DateUtil date = new DateUtil(31, 12, 2024);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(1, date.getMonth());
        assertEquals(2025, date.getYear());
        System.out.println("testBoundary_Year2024_Dec31 PASSED");
    }
}