package org.example;

import java.util.ArrayList;
import java.util.Random;

public class DataGenerator {

  Random random = new Random();

  public Integer[] randomSortData(int number) {
    Integer[] randomArray = new Integer[number];
    for (int i = 1; i < number; i++) {
      randomArray[i] = random.nextInt(number);
    }
    return randomArray;
  }

  public  Integer[] ascendingSortData(Integer number){
    ArrayList<Integer> arrList1 = new ArrayList<>();
    for (int i = 1; i <= number; i++) {
      arrList1.add(i);
    }
    Integer[] ascendingArray = new Integer[arrList1.size()];
    return  arrList1.toArray(ascendingArray);
  }

  public  Integer[] descendingSortData(Integer number){
    ArrayList<Integer> arrList2 = new ArrayList<>();
    for (int i = number; 0 <= i; i--) {
      arrList2.add(i);
    }
    Integer[] ascendingArray = new Integer[arrList2.size()];
    return  arrList2.toArray(ascendingArray);
  }
};
