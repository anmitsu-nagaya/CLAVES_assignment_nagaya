package org.example;

import java.util.ArrayList;
import java.util.List;

public class RunMeasurement {
    SortAlgorithms sortAlgorithms = new SortAlgorithms();
    DataGenerator dataGenerator = new DataGenerator();

    public  void runResult(int number) {
      List<Object> bubbleRandomList = runBubbleRandom(number);
      List<Object> bubbleAscendingList = runBubbleAscending(number);
      List<Object> bubbleDescendingList = runBubbleDescending(number);
      List<Object> mergeRandomList = runMergeRandom(number);
      List<Object> mergeAscendingList = runMergeAscending(number);
      List<Object> mergeDescendingList = runMergeDescending(number);

      System.out.println("ランダムバブルソート\n"+"計測時間："+bubbleRandomList.get(0)+"\n"+"使用メモリ"+bubbleRandomList.get(1)+"\n"+"配列ソート結果"+bubbleRandomList.get(2));
      System.out.println("昇順バブルソート\n"+"計測時間："+bubbleAscendingList.get(0)+"\n"+"使用メモリ"+bubbleAscendingList.get(1)+"\n"+"配列ソート結果"+bubbleAscendingList.get(2));
      System.out.println("降順バブルソート\n"+"計測時間："+bubbleDescendingList.get(0)+"\n"+"使用メモリ"+bubbleDescendingList.get(1)+"\n"+"配列ソート結果"+bubbleDescendingList.get(2));
      System.out.println("ランダムマージソート\n"+"計測時間："+mergeRandomList.get(0)+"\n"+"使用メモリ"+mergeRandomList.get(1)+"\n"+"配列ソート結果"+mergeRandomList.get(2));
      System.out.println("昇順マージソート\n"+"計測時間："+mergeAscendingList.get(0)+"\n"+"使用メモリ"+mergeAscendingList.get(1)+"\n"+"配列ソート結果"+mergeAscendingList.get(2));
      System.out.println("降順マージソート\n"+"計測時間："+mergeDescendingList.get(0)+"\n"+"使用メモリ"+mergeDescendingList.get(1)+"\n"+"配列ソート結果"+mergeDescendingList.get(2));
    }

      //バブルソート　ランダム
    public List<Object> runBubbleRandom(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
      long bubbleRandomStartTime = System.currentTimeMillis();
      Integer[] result =   sortAlgorithms.bubbleSort(dataGenerator.randomSortData(number));
      long bubbleRandomEndTime = System.currentTimeMillis();
      long bubbleRandomFreeMemory = Runtime.getRuntime().freeMemory();
      long bubbleRandomTime = bubbleRandomEndTime - bubbleRandomStartTime;
      long bubbleRandomMemory = firstMemory - bubbleRandomFreeMemory;

      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleRandomTime);
      list.add(bubbleRandomMemory);

      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };


    //バブルソート　昇順
    public List<Object> runBubbleAscending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long bubbleAscendingStartTime = System.currentTimeMillis();
      Integer[] result = sortAlgorithms.bubbleSort (dataGenerator.ascendingSortData(number));
    long bubbleAscendingEndTime = System.currentTimeMillis();
    long bubbleAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleAscendingTime = bubbleAscendingEndTime-bubbleAscendingStartTime;
    long bubbleAscendingMemory = firstMemory-bubbleAscendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleAscendingTime);
      list.add(bubbleAscendingMemory);

      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };

    //バブルソート　降順
    public List<Object> runBubbleDescending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long bubbleDescendingStartTime = System.currentTimeMillis();
      Integer[] result = sortAlgorithms.bubbleSort (dataGenerator.descendingSortData(number));
    long bubbleDescendingEndTime = System.currentTimeMillis();
    long bubbleDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleDescendingTime = bubbleDescendingEndTime-bubbleDescendingStartTime;
    long bubbleDescendingMemory = firstMemory-bubbleDescendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(bubbleDescendingTime);
      list.add(bubbleDescendingMemory);

      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };

    //マージソート　ランダム
    public List<Object> runMergeRandom(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeRandomStartTime = System.currentTimeMillis();
      Integer[] result = sortAlgorithms.mergeArray(dataGenerator.randomSortData(number));
    long mergeRandomEndTime = System.currentTimeMillis();
    long mergeRandomFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeRandomTime = mergeRandomEndTime-mergeRandomStartTime;
    long mergeRandomMemory = firstMemory-mergeRandomFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeRandomTime);
      list.add(mergeRandomMemory);
      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };

    //バブルソート　昇順
    public List<Object> runMergeAscending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeAscendingStartTime = System.currentTimeMillis();
      Integer[] result = sortAlgorithms.mergeArray(dataGenerator.ascendingSortData(number));
    long mergeAscendingEndTime = System.currentTimeMillis();
    long mergeAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeAscendingTime = mergeAscendingEndTime-mergeAscendingStartTime;
    long mergeAscendingMemory = firstMemory-mergeAscendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeAscendingTime);
      list.add(mergeAscendingMemory);
      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };

    //バブルソート　降順
    public List<Object> runMergeDescending(int number) {
      long firstMemory = Runtime.getRuntime().freeMemory();
    long mergeDescendingStartTime = System.currentTimeMillis();
      Integer[] result = sortAlgorithms.mergeArray(dataGenerator.descendingSortData(number));
    long mergeDescendingEndTime = System.currentTimeMillis();
    long mergeDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeDescendingTime = mergeDescendingEndTime-mergeDescendingStartTime;
    long mergeDescendingMemory = firstMemory-mergeDescendingFreeMemory;
      ArrayList<Object> list = new ArrayList<>();
      list.add(mergeDescendingTime);
      list.add(mergeDescendingMemory);
      ArrayList<Integer> headResultList = new ArrayList<>();
      for (int i = 0; i<=4;i++ ){
        headResultList.add(result[i]);
      };

      ArrayList<Integer> lastResultList = new ArrayList<>();
      for (int i = number-6; i<number-1;i++ ){
        lastResultList.add(result[i]);
      };

      String s = headResultList + "・・・" + lastResultList;
      list.add(s);
      return list;
    };

};
