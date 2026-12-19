package org.java.designpattern;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SingletonDP implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    String s="Test";
    private static SingletonDP singletonDP= new SingletonDP();
    private SingletonDP(){
    if(singletonDP!=null) {
        throw new RuntimeException("Use getInstance() method to create");
    }
    }
    public static SingletonDP getObject(){
        return singletonDP;
    }
    protected Object readResolve(){
        return singletonDP;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return singletonDP;
    }

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException, ClassNotFoundException, CloneNotSupportedException {
        String s1 = "One";
        s1.concat("TWO");
        s1.concat("THREE");
        System.out.println(s1);
        SingletonDP obj1=SingletonDP.getObject();
        SingletonDP obj2=SingletonDP.getObject();
        SingletonDP obj3=SingletonDP.getObject();
        System.out.println(obj1==obj2);

        System.out.println(obj1.s+" "+obj2.s+" "+obj3.s);
        System.out.println(obj1.hashCode()+" "+obj2.hashCode()+" "+obj3.hashCode());
        /**
         *
         1. Reflection

         Java's Reflection API can bypass the private modifier of a constructor at runtime.
         • How it breaks. Calling constructor.setAccessible(true) followed by constructor.newInstance() forces the creation of a second object.
         • How to prevent it. Throw an exception inside the private constructor if instance != null, or implement the Singleton as an enum (Java guarantees enum values are instantiated only once).

         Constructor<SingletonDP> constructor=SingletonDP.class.getDeclaredConstructor();
         constructor.setAccessible(true);
         SingletonDP obj4=constructor.newInstance();
         System.out.println(obj4.hashCode());
         System.out.println(obj1==obj4);

         */

        /**
         2. Serialization & Deserialization

         If your Singleton implements Serializable, saving its state to a file and reading it back will generate a brand-new object.
         • How it breaks. ObjectInputStream.readObject() bypasses the constructor and allocates a new instance in memory.
         • How to prevent it. Implement the readResolve() method in your Singleton class to return the existing instance:java
         protected Object readResolve() {
         return instance;
         }

         3. Cloning

         If the Singleton class implements Cloneable (or inherits it from a superclass), calling .clone() creates a duplicate object.
         • How it breaks. Singleton instance2 = (Singleton) instance1.clone(); copies the object without calling the constructor.
         • How to prevent it. Override the clone() method and throw a CloneNotSupportedException (or return the existing instance).

         4. Multithreading

         A basic lazy-initialized Singleton is not thread-safe.
         • How it breaks. If two threads execute if (instance == null) at the exact same time, both will evaluate it as true and create separate instances.
         • How to prevent it. Use Double-Checked Locking with a volatile instance variable and a synchronized block, or use the Bill Pugh Singleton (static inner helper class).

         5. Multiple Classloaders

         • How it breaks. In complex environments (like web containers or plugin architectures), if two custom classloaders load the same Singleton class independently, each classloader creates its own separate instance.
         • How to prevent it. Ensure the Singleton class is loaded by a common parent classloader.
         */



        ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("obj.ser"));
        objectOutputStream.writeObject(obj1);
        objectOutputStream.close();
        System.out.println("Serialization done");

        ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("obj.ser"));
        SingletonDP obj5=(SingletonDP)objectInputStream.readObject();
        System.out.println(obj5.hashCode());
        System.out.println(obj1==obj5);

        SingletonDP obj6=(SingletonDP)obj1.clone();
        System.out.println(obj6.hashCode());
        System.out.println(obj1==obj6);

        //List<String> list = Arrays.asList("apple","apple","banana","apple","orange","banana","papaya");
        //System.out.println(list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

    }
}
