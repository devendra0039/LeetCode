str = ["test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"]
emailSet = set()
for ele in str:
    splitedEmail=ele.split("@")
    name = ""
    for char in splitedEmail[0]:
        if char == ".":
            continue
        elif char == "+":
            break
        else:
            name=name+char
    emailSet.add(name+"@"+splitedEmail[1])
print(emailSet)
print(len(emailSet))
