import re
s="This is Form16 submis$ion date"
splitedword= s.split()
count=0
regex = re.compile('[@_!#$%^&*()<>?/\|}{~:]')
vowels = "aeiouAEIOU"
for i in range(len(splitedword)):
    splitedword[i].lower()
    has_vowels = any(char in vowels for char in splitedword[i])
    has_consonants = any(char.isalpha() and char not in vowels for char in splitedword[i])
    if(len(splitedword[i])<3):
        continue
    elif(regex.search(splitedword[i])==None and has_vowels and has_consonants ):
        count+=1

print(count)



    