Here’s a curated 50-question list of String + Map-based Java problems, broken down by years of experience (0 to 5 years), with input and expected output for each. These questions are practical and often asked in interviews.

⸻

🧑‍💻 0–1 Years Experience (Beginner Level)

#	Question	Input	Output
1	Count frequency of characters in a string	“banana”	{b=1, a=3, n=2}
2	Find first non-repeating character	“swiss”	'w'
3	Check if two strings are anagrams	“listen”, “silent”	true
4	Find duplicate characters	“programming”	[r, g, m]
5	Check if a string can be rearranged to form a palindrome	“civic”	true
6	Find first repeated character	“geeksforgeeks”	'e'
7	Remove duplicate characters (keep order)	“programming”	"progamin"
8	Replace repeated characters with ‘*’	“apple”	"ap*le"
9	Count vowels and consonants	“interview”	{vowels=4, consonants=5}
10	Count uppercase and lowercase letters	“JavaProgramming”	{upper=2, lower=13}


⸻

🧑‍🎓 1–2 Years Experience

#	Question	Input	Output
11	Group characters by frequency	“tree”	{t=1, r=1, e=2}
12	Sort characters by frequency	“cccaaa”	"aaaccc" or "cccaaa"
13	Longest substring without repeating characters	“abcabcbb”	3
14	Minimum window substring with all characters of another string	s = “ADOBECODEBANC”, t=“ABC”	"BANC"
15	Count all anagram substrings	“forxxorfxdofr”, “for”	3
16	Count palindromic characters	“racecar”	true
17	First word with unique characters	“red green blue red green”	"blue"
18	Count words in a sentence	“the dog and the cat”	{the=2, dog=1, and=1, cat=1}
19	Most frequent word	“apple banana apple orange”	"apple"
20	Find the highest frequency character	“helloooworld”	'o'


⸻

🧑‍💼 2–3 Years Experience

#	Question	Input	Output
21	Group words by frequency	“a b a c b c c”	{a=2, b=2, c=3}
22	Check if all characters have same frequency	“abab”	true
23	Frequency of digits in a string	“a1b2c3a4”	{1=1, 2=1, 3=1, 4=1}
24	Print frequency of each word with LinkedHashMap	“dog cat dog”	{dog=2, cat=1}
25	Count number of unique characters in every window of size k	“abcabc”, k=3	[3,3,3,2]
26	Count number of substrings with equal number of 0s and 1s	“0101”	4
27	Reverse frequency order of characters	“abbccc”	['c','b','a']
28	Count even and odd frequency characters	“aabbbccdd”	{even=3, odd=1}
29	Map<String, Integer> with lowercase conversion	“Java java”	{java=2}
30	Count occurrences of character pair (bigram)	“hello”	{he=1, el=1, ll=1, lo=1}


⸻

👨‍🔧 3–4 Years Experience

#	Question	Input	Output
31	Check if string contains all characters of another string	“abcdef”, “fed”	true
32	Check if string is a permutation of palindrome	“tactcoa”	true
33	Group anagrams	[“bat”,“tab”,“cat”]	[["bat","tab"],["cat"]]
34	Character frequency in every kth index	“abcdefabc”, k=3	{a=2, d=1}
35	Frequency of each character in lexicographical order	“cbabc”	{a=1, b=2, c=2}
36	Count pairs of characters with same frequency	“aabbcc”	3 (a,b,c all appear 2 times)
37	Maximum frequency substring of size k	“abcabcabc”, k=3	"abc"
38	Find if map of character frequencies is palindrome	“aabbcc”	true
39	Frequency-based sorting of string characters	“tree”	"eetr" or "eert"
40	Find missing lowercase characters in string	“thequickbrownfxjmpsvlazydg”	'c' missing returns false


⸻

👨‍💼 4–5 Years Experience (Advanced Map Logic)

#	Question	Input	Output
41	Pattern match string to word format	pattern=“abba”, string=“dog cat cat dog”	true
42	Find top K frequent words	[“apple”, “banana”, “apple”], k=1	"apple"
43	Custom frequency comparator	“ddccbbbaaa”	"aaabbbccdd"
44	Frequency Map of each substring of size K	“aabba”, K=2	[{a=2}, {a=1,b=1}...]
45	Create frequency map using stream API	“success”	{s=3, u=1, c=2, e=1}
46	Create sorted frequency map using TreeMap	“dcbaabcd”	{a=2, b=2, c=2, d=2}
47	Frequency of words ignoring case sensitivity	“Java java JAVA”	{java=3}
48	Count duplicate bigrams	“hellohello”	{he=2, el=2, ll=2, lo=2, oh=1}
49	Merge multiple frequency maps into one	Map1: {a=2}, Map2: {a=3}	{a=5}
50	Store character + index list as Map<Character, List>	“banana”	{b=[0], a=[1,3,5], n=[2,4]}


⸻

✅ Want Java Code?

If you’d like, I can:
•	✅ Provide code for each section (0–1 yrs, 2–3 yrs, etc.)
•	✅ Generate a full Java class file with all 50 methods
•	✅ Add JUnit tests for each method

Would you like:
•	A single file with all 50 methods?
•	Or code for a specific year range (e.g. 0–2 years)?

Let me know!