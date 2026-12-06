# Vilka tables behöver systemet hålla koll på
Jag har skapat sections, employees, competences, employee_competences och keycards
Employee_competences är viktig för länkar ihop employee_id och competence_id. Dvs knyter kompetensen med den anställde.

# vilka attributer ska entiterna hålla koll på
Alla tables har viktiga attributer som id för att man enkelt ska kunna koppla dessa tables med varandra. Till exempel
har employees section_id som en attribut efter som en anställd måste ha en avdelning att jobba på. Men ingen keycard_id
eftersom det inte är ett krav att ha passerkort. 
Competences har en competence_id (PK) som gär att alla kompetenser har en id för att employee_competences ska kunna koppla 
en kompetens med en anställd. Employee_competences har employee_id och competence_id som FK. 

# Likheten mellan min javaapp och sql?
Min javaapp har lik struktur som sql efter som istället för tables med attributer har jag skapat employee osv klasser
med samma attributer som i sql filen. Jag har inte skapat en employeeCompetences klass eftersom Person klassen lagrar
alla kompetenser i en ArrayList. I java appen finns det flera restriktioner likt sql filen. T.ex. går det inte att 
lägga till "java" flera gånger på samma person. Samt att en anställd måste ha en section annars får man en IllegalArgumentException.
Keycard och Competence är dom enda klasserna som är oberoende av Person klassen vilket gör att Person måste inte ha 
en keycard eller kompetens. 

# SQL bild G1
![img.png](bilder/img.png)

# SQL bild G2
![img_1.png](bilder/img_1.png)

# SQL bild G3
![img.png](img.png)

# SQL bild VG1
![img_3.png](bilder/img_3.png)

# SQL bild VG2
![img_4.png](bilder/img_4.png)

# Svar på VG3a
En anställd syns på flera rader ifall anställde har flera kompetenser. Detta är för att varje kompetens behöver lagras
på en rad. Det går inte att lägga in flera kompetenser på en rad om jag inte aktivt skriver in det, vilket hade varit 
klumpigt.
![img_5.png](bilder/img_5.png)
![img_6.png](bilder/img_6.png)

# Svar på VGb
Med left join så visas resultat även om den är null eftersom den då inkluderar allt på vänster sidan även om den inte
matchar vad som är på höger. 
![img_7.png](bilder/img_7.png)
![img_8.png](bilder/img_8.png)
![img_9.png](bilder/img_9.png)
![img_10.png](bilder/img_10.png)

# Svar på VG4
Med leftjoin så matchar inte section_id med någon employee_id och därför kommer "tomavdelning" ändå upp men den är NULL
för att det finns ingen anställd där. Det finns ingen employee med section_id 4, alltså den tomma avdelningen. 
Inner join exkluderar när det inte finns en matchning
![img_11.png](bilder/img_11.png)
![img_12.png](bilder/img_12.png)


