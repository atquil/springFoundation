package com.atquil.springfoundation._2_BeansAndIoC;

/**
 * @author atquil
 */

// This is a simple class that our main class depends on.
// In a real-world scenario, this could be a service, repository, or utility.
class SomeClassThatWeNeed {
    public void doSomething() {
        System.out.println("Doing something important...");
    }
}

public class _3_UnderstandingIoC {

    // This is the dependency we want to use.
    // In Spring, such dependencies are typically injected by the container.
    private final SomeClassThatWeNeed someClassThatWeNeed;

    /**
     * ❌ Manual Instantiation — NOT IoC
     * Here, the class is directly creating its own dependency.
     * This tightly couples the class to the implementation and makes testing harder.
     */
    public _3_UnderstandingIoC() {
        this.someClassThatWeNeed = new SomeClassThatWeNeed();
    }

    /**
     * ✅ Constructor Injection — IoC Friendly
     * This constructor expects the dependency to be provided externally.
     * In Spring, the IoC container will automatically inject this bean.
     */
    public _3_UnderstandingIoC(SomeClassThatWeNeed someClassThatWeNeed) {
        this.someClassThatWeNeed = someClassThatWeNeed;
    }

    public void execute() {
        someClassThatWeNeed.doSomething();
    }
}
