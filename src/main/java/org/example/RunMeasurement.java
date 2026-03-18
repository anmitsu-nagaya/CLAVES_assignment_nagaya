package org.example;

import java.util.ArrayList;
import java.util.List;

public class RunMeasurement {
    SortAlgorithms sortAlgorithms = new SortAlgorithms();
    DataGenerator dataGenerator = new DataGenerator();

    public  void runResult(int number) {
      List<Object> bubbleRandomList = runBubbleRandom(number);
      List<Object> bubbleAscendingList = runBubbleAscending(number);
      List<Object> bubbleDscendingList = runBubbleDescending(number);
      List<Object> mergeRandomList = runMergeRandom(number);
      List<Object> mergeAscendingList = runMergeAscending(number);
      List<Object> mergeDscendingList = runMergeDescending(number);

      System.out.println("ランダムバブルソート\n"+"計測時間："+bubbleRandomList.getFirst()+"\n"+"使用メモリ"+bubbleRandomList.getLast());
      System.out.println("昇順バブルソート\n"+"計測時間："+bubbleAscendingList.getFirst()+"\n"+"使用メモリ"+bubbleAscendingList.getLast());
      System.out.println("降順バブルソート\n"+"計測時間："+bubbleDscendingList.getFirst()+"\n"+"使用メモリ"+bubbleDscendingList.getLast());
      System.out.println("ランダムマージソート\n"+"計測時間："+mergeRandomList.getFirst()+"\n"+"使用メモリ"+mergeRandomList.getLast());
      System.out.println("昇順マージソート\n"+"計測時間："+mergeAscendingList.getFirst()+"\n"+"使用メモリ"+mergeAscendingList.getLast());
      System.out.println("降順マージソート\n"+"計測時間："+mergeDscendingList.getFirst()+"\n"+"使用メモリ"+mergeDscendingList.getLast());
    }

      //バブルソート　ランダム
    public List<Object> runBubbleRandom(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
      long bubbleRandomStartTime = System.currentTimeMillis();
      sortAlgorithms.bubbleSort(dataGenerator.randomSortData(number));
      long bubbleRandomEndTime = System.currentTimeMillis();
      long bubbleRandomFreeMemory = Runtime.getRuntime().freeMemory();
      long bubbleRandomTime = bubbleRandomEndTime - bubbleRandomStartTime;
      long bubbleRandomMemory = firstMemory - bubbleRandomFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleRandomTime);
      list.add(bubbleRandomMemory);
      return list;
    };


    //バブルソート　昇順
    public List<Object> runBubbleAscending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long bubbleAscendingStartTime = System.currentTimeMillis();
    sortAlgorithms.bubbleSort (dataGenerator.ascendingSortData(number));
    long bubbleAscendingEndTime = System.currentTimeMillis();
    long bubbleAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleAscendingTime = bubbleAscendingEndTime-bubbleAscendingStartTime;
    long bubbleAscendingMemory = firstMemory-bubbleAscendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleAscendingTime);
      list.add(bubbleAscendingMemory);
      return list;
    };

    //バブルソート　降順
    public List<Object> runBubbleDescending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long bubbleDescendingStartTime = System.currentTimeMillis();
    sortAlgorithms.bubbleSort (dataGenerator.descendingSortData(number));
    long bubbleDescendingEndTime = System.currentTimeMillis();
    long bubbleDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleDescendingTime = bubbleDescendingEndTime-bubbleDescendingStartTime;
    long bubbleDescendingMemory = firstMemory-bubbleDescendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleDescendingTime);
      list.add(bubbleDescendingMemory);
      return list;
    };

    //マージソート　ランダム
    public List<Object> runMergeRandom(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeRandomStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.randomSortData(number));
    long mergeRandomEndTime = System.currentTimeMillis();
    long mergeRandomFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeRandomTime = mergeRandomEndTime-mergeRandomStartTime;
    long mergeRandomMemory = firstMemory-mergeRandomFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeRandomTime);
      list.add(mergeRandomMemory);
      return list;
    };

    //バブルソート　昇順
    public List<Object> runMergeAscending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeAscendingStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.ascendingSortData(number));
    long mergeAscendingEndTime = System.currentTimeMillis();
    long mergeAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeAscendingTime = mergeAscendingEndTime-mergeAscendingStartTime;
    long mergeAscendingMemory = firstMemory-mergeAscendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeAscendingTime);
      list.add(mergeAscendingMemory);
      return list;
    };

    //バブルソート　降順
    public List<Object> runMergeDescending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeDescendingStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.descendingSortData(number));
    long mergeDescendingEndTime = System.currentTimeMillis();
    long mergeDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeDescendingTime = mergeDescendingEndTime-mergeDescendingStartTime;
    long mergeDescendingMemory = firstMemory-mergeDescendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeDescendingTime);
      list.add(mergeDescendingMemory);
      return list;
    };

};
