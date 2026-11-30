# LeetCode 刷题记录（Java）

每道题一个文件，文件里有题目描述、我的解法和 `main` 里的测试用例。部分题保留了先写的暴力版和后改的优化版，方便对比。

## 数组

| 题号 | 题目 | 难度 | 思路 | 代码 |
|---|---|---|---|---|
| [27](https://leetcode.cn/problems/remove-element/) | 移除元素 | 简单 | 快慢指针 | [RemoveElement.java](数组/RemoveElement.java) |
| [704](https://leetcode.cn/problems/binary-search/) | 二分查找 | 简单 | 二分，左闭右闭区间 | [BinarySearch.java](数组/BinarySearch.java) |
| [977](https://leetcode.cn/problems/squares-of-a-sorted-array/) | 有序数组的平方 | 简单 | 插入排序 O(n²) → 对撞指针 O(n) | [SortedSquares.java](数组/SortedSquares.java)、[双指针版](数组/SortedSquaresTwoPointer.java) |
| [209](https://leetcode.cn/problems/minimum-size-subarray-sum/) | 长度最小的子数组 | 中等 | 暴力 O(n²) → 滑动窗口 O(n) | [MinSubArrayLen.java](数组/MinSubArrayLen.java) |
| [59](https://leetcode.cn/problems/spiral-matrix-ii/) | 螺旋矩阵 II | 中等 | 方向数组模拟，碰边或已填就右转 | [GenerateMatrix.java](数组/GenerateMatrix.java) |
| 自拟 | 最长连续不小于目标值的一段 | — | 一次遍历，记录每段起止 | [LongestRunAboveTarget.java](数组/LongestRunAboveTarget.java) |

## 运行

每个文件都能单独运行（需要 JDK 25，部分文件用了简化的 `void main()` 写法）：

```bash
cd 数组
java BinarySearch.java
```

## 刷题方法

第一次可以看讲解，看懂后关掉自己重敲；过两天不看提示再写一遍，写对才算会。

## 计划

- [x] 数组
- [ ] 哈希表
- [ ] 链表
- [ ] 字符串
- [ ] 栈与队列
- [ ] 二叉树
