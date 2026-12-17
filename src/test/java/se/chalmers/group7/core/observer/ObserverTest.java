package se.chalmers.group7.core.observer;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Objects;
import org.junit.jupiter.api.*;
import se.chalmers.group7.common.observer.Observer;

public class ObserverTest {
  private Observer observer;
  private DummyClass dummy;

  private class DummyClass {
    private String test1 = "";
    private String test2 = "";

    public String getTest1() {
      return test1;
    }

    public void setTest1(String test1) {
      this.test1 = test1;
    }

    public String getTest2() {
      return test2;
    }

    public void setTest2(String test2) {
      this.test2 = test2;
    }
  }

  @BeforeEach
  void createObserver() {
    observer = new Observer();
  }

  @BeforeEach
  void createDummy() {
    dummy = new DummyClass();
  }

  @Test
  @DisplayName("Observer can observe the change of a string parameter from a getter")
  void observerObservesStringChange() {
    dummy.setTest1("test1");
    dummy.setTest2("test1");

    observer.subscribe(dummy::getTest1, value -> dummy.setTest2(value));

    assertEquals(dummy.getTest1(), dummy.getTest2());

    dummy.setTest1("test2");

    assertNotEquals(dummy.getTest1(), dummy.getTest2());

    observer.poll();

    assertEquals(dummy.getTest1(), dummy.getTest2());
  }

  @Test
  @DisplayName("custom equality function works")
  void observerEqualityFunctionWorks() {
    dummy.setTest1("test1");
    dummy.setTest2("test1");

    observer.subscribe(
        dummy::getTest1,
        value -> dummy.setTest2(value),
        (oldValue, newValue) ->
            Objects.equals(oldValue, newValue) || Objects.equals(newValue, "test2"));

    assertEquals(dummy.getTest1(), dummy.getTest2());

    dummy.setTest1("test2");

    observer.poll();

    assertEquals("test2", dummy.getTest1());
    assertEquals("test1", dummy.getTest2());

    dummy.setTest1("test3");

    assertNotEquals(dummy.getTest1(), dummy.getTest2());

    observer.poll();

    assertEquals(dummy.getTest1(), dummy.getTest2());
  }
}
