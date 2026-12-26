# ⚡ LeetCode Solutions (Java Engine)

[![LeetCode Profile](https://img.shields.io/badge/LeetCode-Govindkalal-FFA116?style=for-the-badge&logo=leetcode&logoColor=black)](https://leetcode.com/u/Govindkalal/)
[![50 Days Badge 2026](https://img.shields.io/badge/Award-50_Days_Badge_2026-brightgreen?style=for-the-badge&logo=leetcode&logoColor=black)](https://leetcode.com/u/Govindkalal/)
[![Java](https://img.shields.io/badge/Language-Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Automated Sync](https://img.shields.io/badge/Sync-LeetHub_v2-2563EB?style=for-the-badge&logo=github&logoColor=white)](https://github.com/arunbhardwaj/LeetHub-2.0)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](LICENSE)

An automated synchronization repository cataloging **Accepted LeetCode algorithmic solutions in Java**, organized by problem difficulty, time complexity, and memory efficiency. Powered by **LeetHub v2**.

---

## 📊 Live LeetCode Progress & Credentials

<div align="center">
  <table border="0">
    <tr>
      <td align="center" width="60%">
        <a href="https://leetcode.com/u/Govindkalal/" target="_blank">
          <img src="https://leetcard.jacoblin.cool/Govindkalal?theme=tokyonight&font=Fira%20Code" alt="Govind's LeetCode Stats" />
        </a>
      </td>
      <td align="center" width="40%">
        <a href="https://leetcode.com/u/Govindkalal/" target="_blank">
          <img src="https://assets.leetcode.com/static_assets/others/50_1080_1080.png" width="130" alt="LeetCode 50 Days Badge 2026" />
        </a>
        <br />
        <strong>🏆 50 Days Badge 2026</strong>
        <br />
        <sub>Earned for 50+ days of disciplined daily problem-solving.</sub>
      </td>
    </tr>
  </table>
</div>

---

## 🔄 Automated Synchronization Architecture

`mermaid
sequenceDiagram
    autonumber
    actor Dev as Developer (Govind)
    participant LC as LeetCode.com
    participant LH as LeetHub v2 Extension
    participant GH as GitHub (LeetCode-Solutions)

    Dev->>LC: Write & Submit Solution (Java)
    LC-->>Dev: Status: ACCEPTED (Runtime, Memory)
    LH->>LC: Intercept Accepted Submission Event
    LH->>LH: Extract Code, Problem Description & Complexity Metrics
    LH->>GH: Automated Git Commit & Push to main
    GH-->>Dev: Increments GitHub Contribution Graph (Green Square)
`

---

## 📂 Repository Structure

Whenever a problem is accepted on LeetCode, LeetHub automatically commits the solution and problem details into clean folders:

`	ext
LeetCode-Solutions/
├── 0001-two-sum/
│   ├── README.md               # Problem description, constraints, and tags
│   └── Solution.java           # Accepted Java code with runtime & memory notes
├── 0015-3sum/
│   ├── README.md
│   └── Solution.java
└── 0200-number-of-islands/
    ├── README.md
    └── Solution.java
`

---

## ⚡ How to Connect LeetHub to this Repository

1. Install **[LeetHub v2](https://chromewebstore.google.com/detail/leethub-v2/mhanfgfagplhgemgemhkfeebcmgknnac)** from the Chrome Web Store.
2. Click the LeetHub extension icon and click **Authorize with GitHub**.
3. Under **Repository Name**, choose **Existing Repository** and select:
   `
   Govindkalal84/LeetCode-Solutions
   `
4. Click **Get Started**.
5. Solve any problem on LeetCode and click **Submit**. Once you see **"Accepted"**, LeetHub will automatically push the code to this repository within 3 seconds!

---

## 👨‍💻 Author

**Govind Sadhanande**  
Java Backend & Full Stack Developer | Bengaluru, India  
- **LeetCode:** [leetcode.com/u/Govindkalal](https://leetcode.com/u/Govindkalal/)  
- **Portfolio:** [govind-portfolio-dev.vercel.app](https://govind-portfolio-dev.vercel.app/)  
- **GitHub:** [@Govindkalal84](https://github.com/Govindkalal84)  
- **LinkedIn:** [linkedin.com/in/govind-sadhanande](https://linkedin.com/in/govind-sadhanande)
<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0027-remove-element) |
| [0033-search-in-rotated-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0035-search-insert-position](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0035-search-insert-position) |
| [0049-group-anagrams](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0049-group-anagrams) |
| [0053-maximum-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0053-maximum-subarray) |
| [0075-sort-colors](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0075-sort-colors) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0150-evaluate-reverse-polish-notation](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0152-maximum-product-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0152-maximum-product-subarray) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0209-minimum-size-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0209-minimum-size-subarray-sum) |
| [0217-contains-duplicate](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0217-contains-duplicate) |
| [0219-contains-duplicate-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0219-contains-duplicate-ii) |
| [0283-move-zeroes](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0283-move-zeroes) |
| [0303-range-sum-query-immutable](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0303-range-sum-query-immutable) |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0349-intersection-of-two-arrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0349-intersection-of-two-arrays) |
| [0350-intersection-of-two-arrays-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0350-intersection-of-two-arrays-ii) |
| [0456-132-pattern](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0456-132-pattern) |
| [0496-next-greater-element-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0503-next-greater-element-ii) |
| [0523-continuous-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0643-maximum-average-subarray-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0643-maximum-average-subarray-i) |
| [0704-binary-search](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0704-binary-search) |
| [0724-find-pivot-index](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0724-find-pivot-index) |
| [0739-daily-temperatures](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0739-daily-temperatures) |
| [0875-koko-eating-bananas](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0875-koko-eating-bananas) |
| [0881-boats-to-save-people](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0881-boats-to-save-people) |
| [0904-fruit-into-baskets](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0904-fruit-into-baskets) |
| [0905-sort-array-by-parity](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0905-sort-array-by-parity) |
| [0918-maximum-sum-circular-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0918-maximum-sum-circular-subarray) |
| [0930-binary-subarrays-with-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [0977-squares-of-a-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0977-squares-of-a-sorted-array) |
| [1004-max-consecutive-ones-iii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1052-grumpy-bookstore-owner](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1052-grumpy-bookstore-owner) |
| [1089-duplicate-zeros](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1089-duplicate-zeros) |
| [1094-car-pooling](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1094-car-pooling) |
| [1248-count-number-of-nice-subarrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1248-count-number-of-nice-subarrays) |
| [1423-maximum-points-you-can-obtain-from-cards](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1423-maximum-points-you-can-obtain-from-cards) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
| [1493-longest-subarray-of-1s-after-deleting-one-element](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1493-longest-subarray-of-1s-after-deleting-one-element) |
| [1749-maximum-absolute-sum-of-any-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1749-maximum-absolute-sum-of-any-subarray) |
| [2090-k-radius-subarray-averages](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2090-k-radius-subarray-averages) |
| [2461-maximum-sum-of-distinct-subarrays-with-length-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2461-maximum-sum-of-distinct-subarrays-with-length-k) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
## Sliding Window
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0003-longest-substring-without-repeating-characters) |
| [0209-minimum-size-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0209-minimum-size-subarray-sum) |
| [0219-contains-duplicate-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0219-contains-duplicate-ii) |
| [0438-find-all-anagrams-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0438-find-all-anagrams-in-a-string) |
| [0567-permutation-in-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0567-permutation-in-string) |
| [0643-maximum-average-subarray-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0643-maximum-average-subarray-i) |
| [0904-fruit-into-baskets](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0904-fruit-into-baskets) |
| [0930-binary-subarrays-with-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0930-binary-subarrays-with-sum) |
| [1004-max-consecutive-ones-iii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1052-grumpy-bookstore-owner](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1052-grumpy-bookstore-owner) |
| [1208-get-equal-substrings-within-budget](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1208-get-equal-substrings-within-budget) |
| [1248-count-number-of-nice-subarrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1248-count-number-of-nice-subarrays) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [1423-maximum-points-you-can-obtain-from-cards](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1423-maximum-points-you-can-obtain-from-cards) |
| [1456-maximum-number-of-vowels-in-a-substring-of-given-length](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1456-maximum-number-of-vowels-in-a-substring-of-given-length) |
| [1493-longest-subarray-of-1s-after-deleting-one-element](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1493-longest-subarray-of-1s-after-deleting-one-element) |
| [2090-k-radius-subarray-averages](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2090-k-radius-subarray-averages) |
| [2461-maximum-sum-of-distinct-subarrays-with-length-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2461-maximum-sum-of-distinct-subarrays-with-length-k) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
## String
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0003-longest-substring-without-repeating-characters) |
| [0020-valid-parentheses](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0020-valid-parentheses) |
| [0049-group-anagrams](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0049-group-anagrams) |
| [0071-simplify-path](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0071-simplify-path) |
| [0125-valid-palindrome](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0125-valid-palindrome) |
| [0242-valid-anagram](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0242-valid-anagram) |
| [0316-remove-duplicate-letters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0316-remove-duplicate-letters) |
| [0387-first-unique-character-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0387-first-unique-character-in-a-string) |
| [0394-decode-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0394-decode-string) |
| [0402-remove-k-digits](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0402-remove-k-digits) |
| [0438-find-all-anagrams-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0438-find-all-anagrams-in-a-string) |
| [0443-string-compression](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0443-string-compression) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
| [0567-permutation-in-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0567-permutation-in-string) |
| [0844-backspace-string-compare](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0844-backspace-string-compare) |
| [1208-get-equal-substrings-within-budget](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1208-get-equal-substrings-within-budget) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [1456-maximum-number-of-vowels-in-a-substring-of-given-length](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1456-maximum-number-of-vowels-in-a-substring-of-given-length) |
## Hash Table
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0003-longest-substring-without-repeating-characters) |
| [0049-group-anagrams](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0049-group-anagrams) |
| [0217-contains-duplicate](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0217-contains-duplicate) |
| [0219-contains-duplicate-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0219-contains-duplicate-ii) |
| [0242-valid-anagram](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0242-valid-anagram) |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0349-intersection-of-two-arrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0349-intersection-of-two-arrays) |
| [0350-intersection-of-two-arrays-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0350-intersection-of-two-arrays-ii) |
| [0387-first-unique-character-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0387-first-unique-character-in-a-string) |
| [0438-find-all-anagrams-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0438-find-all-anagrams-in-a-string) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
| [0496-next-greater-element-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0496-next-greater-element-i) |
| [0523-continuous-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0567-permutation-in-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0567-permutation-in-string) |
| [0904-fruit-into-baskets](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0904-fruit-into-baskets) |
| [0930-binary-subarrays-with-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [1248-count-number-of-nice-subarrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1248-count-number-of-nice-subarrays) |
| [1358-number-of-substrings-containing-all-three-characters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1358-number-of-substrings-containing-all-three-characters) |
| [2461-maximum-sum-of-distinct-subarrays-with-length-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2461-maximum-sum-of-distinct-subarrays-with-length-k) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0035-search-insert-position](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0035-search-insert-position) |
| [0069-sqrtx](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0069-sqrtx) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0209-minimum-size-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0209-minimum-size-subarray-sum) |
| [0349-intersection-of-two-arrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0349-intersection-of-two-arrays) |
| [0350-intersection-of-two-arrays-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0350-intersection-of-two-arrays-ii) |
| [0367-valid-perfect-square](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0367-valid-perfect-square) |
| [0456-132-pattern](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0456-132-pattern) |
| [0704-binary-search](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0704-binary-search) |
| [0875-koko-eating-bananas](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0875-koko-eating-bananas) |
| [1004-max-consecutive-ones-iii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1208-get-equal-substrings-within-budget](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1208-get-equal-substrings-within-budget) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
## Prefix Sum
|  |
| ------- |
| [0209-minimum-size-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0209-minimum-size-subarray-sum) |
| [0303-range-sum-query-immutable](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0303-range-sum-query-immutable) |
| [0523-continuous-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0724-find-pivot-index](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0724-find-pivot-index) |
| [0930-binary-subarrays-with-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [1004-max-consecutive-ones-iii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1094-car-pooling](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1094-car-pooling) |
| [1208-get-equal-substrings-within-budget](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1208-get-equal-substrings-within-budget) |
| [1248-count-number-of-nice-subarrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1248-count-number-of-nice-subarrays) |
| [1423-maximum-points-you-can-obtain-from-cards](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1423-maximum-points-you-can-obtain-from-cards) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0027-remove-element) |
| [0075-sort-colors](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0075-sort-colors) |
| [0125-valid-palindrome](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0125-valid-palindrome) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0283-move-zeroes](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0283-move-zeroes) |
| [0349-intersection-of-two-arrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0349-intersection-of-two-arrays) |
| [0350-intersection-of-two-arrays-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0350-intersection-of-two-arrays-ii) |
| [0443-string-compression](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0443-string-compression) |
| [0567-permutation-in-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0567-permutation-in-string) |
| [0844-backspace-string-compare](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0844-backspace-string-compare) |
| [0881-boats-to-save-people](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0881-boats-to-save-people) |
| [0905-sort-array-by-parity](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0905-sort-array-by-parity) |
| [0977-squares-of-a-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0977-squares-of-a-sorted-array) |
| [1089-duplicate-zeros](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1089-duplicate-zeros) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0015-3sum) |
| [0049-group-anagrams](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0049-group-anagrams) |
| [0075-sort-colors](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0075-sort-colors) |
| [0217-contains-duplicate](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0242-valid-anagram) |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0349-intersection-of-two-arrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0349-intersection-of-two-arrays) |
| [0350-intersection-of-two-arrays-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0350-intersection-of-two-arrays-ii) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
| [0881-boats-to-save-people](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0881-boats-to-save-people) |
| [0905-sort-array-by-parity](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0905-sort-array-by-parity) |
| [0977-squares-of-a-sorted-array](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0977-squares-of-a-sorted-array) |
| [1094-car-pooling](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1094-car-pooling) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0011-container-with-most-water) |
| [0316-remove-duplicate-letters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0316-remove-duplicate-letters) |
| [0402-remove-k-digits](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0402-remove-k-digits) |
| [0881-boats-to-save-people](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0881-boats-to-save-people) |
## Quicksort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0075-sort-colors) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0075-sort-colors) |
## Timsort
|  |
| ------- |
| [0881-boats-to-save-people](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0881-boats-to-save-people) |
## Divide and Conquer
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0053-maximum-subarray) |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0918-maximum-sum-circular-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0918-maximum-sum-circular-subarray) |
## Dynamic Programming
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0053-maximum-subarray) |
| [0152-maximum-product-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0152-maximum-product-subarray) |
| [0918-maximum-sum-circular-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0918-maximum-sum-circular-subarray) |
| [1493-longest-subarray-of-1s-after-deleting-one-element](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1493-longest-subarray-of-1s-after-deleting-one-element) |
| [1749-maximum-absolute-sum-of-any-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1749-maximum-absolute-sum-of-any-subarray) |
## Queue
|  |
| ------- |
| [0387-first-unique-character-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0387-first-unique-character-in-a-string) |
| [0918-maximum-sum-circular-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0918-maximum-sum-circular-subarray) |
## Monotonic Queue
|  |
| ------- |
| [0918-maximum-sum-circular-subarray](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0918-maximum-sum-circular-subarray) |
## Heap (Priority Queue)
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
| [1094-car-pooling](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1094-car-pooling) |
## Bucket Sort
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
## Counting
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
| [0387-first-unique-character-in-a-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0387-first-unique-character-in-a-string) |
| [0451-sort-characters-by-frequency](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0451-sort-characters-by-frequency) |
## Quickselect
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0347-top-k-frequent-elements) |
## Math
|  |
| ------- |
| [0069-sqrtx](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0069-sqrtx) |
| [0150-evaluate-reverse-polish-notation](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0367-valid-perfect-square](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0367-valid-perfect-square) |
| [0523-continuous-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0523-continuous-subarray-sum) |
| [1248-count-number-of-nice-subarrays](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1248-count-number-of-nice-subarrays) |
## Pigeonhole Principle
|  |
| ------- |
| [0523-continuous-subarray-sum](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0523-continuous-subarray-sum) |
## Newton's Method
|  |
| ------- |
| [0069-sqrtx](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0069-sqrtx) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0020-valid-parentheses) |
| [0071-simplify-path](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0071-simplify-path) |
| [0150-evaluate-reverse-polish-notation](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0155-min-stack](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0155-min-stack) |
| [0316-remove-duplicate-letters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0316-remove-duplicate-letters) |
| [0394-decode-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0394-decode-string) |
| [0402-remove-k-digits](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0402-remove-k-digits) |
| [0456-132-pattern](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0456-132-pattern) |
| [0496-next-greater-element-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0503-next-greater-element-ii) |
| [0739-daily-temperatures](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0739-daily-temperatures) |
| [0844-backspace-string-compare](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0844-backspace-string-compare) |
| [0901-online-stock-span](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0901-online-stock-span) |
## Bracket Sequences
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0020-valid-parentheses) |
## Design
|  |
| ------- |
| [0155-min-stack](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0155-min-stack) |
| [0303-range-sum-query-immutable](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0303-range-sum-query-immutable) |
| [0901-online-stock-span](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0901-online-stock-span) |
## Recursion
|  |
| ------- |
| [0394-decode-string](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0394-decode-string) |
## Monotonic Stack
|  |
| ------- |
| [0316-remove-duplicate-letters](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0316-remove-duplicate-letters) |
| [0402-remove-k-digits](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0402-remove-k-digits) |
| [0456-132-pattern](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0456-132-pattern) |
| [0496-next-greater-element-i](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0503-next-greater-element-ii) |
| [0739-daily-temperatures](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0739-daily-temperatures) |
| [0901-online-stock-span](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0901-online-stock-span) |
## Data Stream
|  |
| ------- |
| [0901-online-stock-span](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0901-online-stock-span) |
## Ordered Set
|  |
| ------- |
| [0456-132-pattern](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0456-132-pattern) |
## Simulation
|  |
| ------- |
| [0844-backspace-string-compare](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/0844-backspace-string-compare) |
| [1094-car-pooling](https://github.com/Govindkalal84/LeetCode-Solutions/tree/master/1094-car-pooling) |
<!---LeetCode Topics End-->