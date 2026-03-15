package org.example;

public class RunTest {
  public  void runTest(int number) {
    SortAlgorithms sortAlgorithms = new SortAlgorithms();
    DataGenerator dataGenerator = new DataGenerator();

    //処理前のJava仮想マシンの空きメモリー量
    long FirstMemory = Runtime.getRuntime().totalMemory();

    //バブルソート　ランダム
    long bubbleRandomStartTime = System.currentTimeMillis();
    sortAlgorithms.bubbleSort (dataGenerator.randomSortData(number));
    long bubbleRandomEndTime = System.currentTimeMillis();
    long bubbleRandomFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleRandomTime = bubbleRandomStartTime-bubbleRandomEndTime;
    long bubbleRandomMemory = FirstMemory-bubbleRandomFreeMemory;

    //バブルソート　昇順
    long bubbleAscendingStartTime = System.currentTimeMillis();
    sortAlgorithms.bubbleSort (dataGenerator.ascendingSortData(number));
    long bubbleAscendingEndTime = System.currentTimeMillis();
    long bubbleAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleAscendingTime = bubbleAscendingStartTime-bubbleAscendingEndTime;
    long bubbleAscendingMemory = bubbleRandomFreeMemory-bubbleAscendingFreeMemory;

    //バブルソート　降順
    long bubbleDescendingStartTime = System.currentTimeMillis();
    sortAlgorithms.bubbleSort (dataGenerator.descendingSortData(number));
    long bubbleDescendingEndTime = System.currentTimeMillis();
    long bubbleDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long bubbleDescendingTime = bubbleDescendingStartTime-bubbleDescendingEndTime;
    long bubbleDescendingMemory = bubbleAscendingFreeMemory-bubbleDescendingFreeMemory;

    //バブルソート　ランダム
    long mergeRandomStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.randomSortData(number));
    long mergeRandomEndTime = System.currentTimeMillis();
    long mergeRandomFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeRandomTime = mergeRandomStartTime-mergeRandomEndTime;
    long mergeRandomMemory = bubbleDescendingFreeMemory-mergeRandomFreeMemory;

    //バブルソート　昇順
    long mergeAscendingStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.ascendingSortData(number));
    long mergeAscendingEndTime = System.currentTimeMillis();
    long mergeAscendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeAscendingTime = mergeAscendingStartTime-mergeAscendingEndTime;
    long mergeAscendingMemory = mergeRandomFreeMemory-mergeAscendingFreeMemory;

    //バブルソート　降順
    long mergeDescendingStartTime = System.currentTimeMillis();
    sortAlgorithms.mergeSort (dataGenerator.descendingSortData(number));
    long mergeDescendingEndTime = System.currentTimeMillis();
    long mergeDescendingFreeMemory = Runtime.getRuntime().freeMemory();
    long mergeDescendingTime = mergeDescendingStartTime-mergeAscendingEndTime;
    long mergeDescendingMemory = mergeAscendingFreeMemory-mergeDescendingFreeMemory;

    //計算結果
    System.out.println("ランダムバブルソート\n"+"計測時間："+bubbleRandomTime+"\n"+"使用メモリ"+bubbleRandomMemory);
    System.out.println("昇順バブルソート\n"+"計測時間："+bubbleAscendingTime+"\n"+"使用メモリ"+bubbleAscendingMemory);
    System.out.println("降順バブルソート\n"+"計測時間："+bubbleDescendingTime+"\n"+"使用メモリ"+bubbleDescendingMemory);
    System.out.println("ランダムマージソート\n"+"計測時間："+mergeRandomTime+"\n"+"使用メモリ"+mergeRandomMemory);
    System.out.println("昇順マージソート\n"+"計測時間："+mergeAscendingTime+"\n"+"使用メモリ"+mergeAscendingMemory);
    System.out.println("降順マージソート\n"+"計測時間："+mergeDescendingTime+"\n"+"使用メモリ"+mergeDescendingMemory);
  }
}
