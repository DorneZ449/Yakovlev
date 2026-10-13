Проект: DataTransfer
Лабораторная работа No 5 ("Programming of mobile devices", часть IIIк)
========================================================================

Задание лабораторной работы: 1) перенести текстовые строки элементов управления в strings.xml;
   2) добавить два флажка (CheckBox).

Что сделано:
- все строки вынесены в res/values/strings.xml;
- добавлены два флажка (checkStipend и checkWork); их состояния
  передаются через Intent (putExtra -> getBooleanExtra) и выводятся
  на втором экране;
- фамилия, год рождения и социальное положение (радиокнопки)
  передаются во SecondActivity и отображаются там.

Как открыть проект:
1. Распакуйте архив целиком (например, в C:\AndroidLabs\).
2. В Android Studio: File -> Open -> выберите папку "DataTransfer".
3. Дождитесь синхронизации Gradle (нужен интернет для первой загрузки
   зависимостей с серверов Google/Maven Central).
4. Запустите приложение кнопкой Run на эмуляторе или устройстве.

ВАЖНО (чтобы не появлялась ошибка "Downloading JDK ... Read timed out"):
- Проект не требует загрузки JDK: используется встроенный (Embedded)
  JDK вашей Android Studio (Gradle JDK = Embedded JBR / jbr).
- Настройки Gradle и AGP: Gradle Gradle 8.7 + Android Gradle Plugin 8.5.2,
  совместимы как с JDK 17, так и с JDK 21.
- Если Android Studio все же спросит про JDK или предложит скачать его -
  нажмите Cancel и выберите в Settings -> Build Tools -> Gradle ->
  Gradle JDK значение "Embedded JDK" (jbr).

Состав проекта (Groovy DSL, Java):
- app/src/main/java/... - исходные классы;
- app/src/main/res/     - ресурсы (layout, strings.xml, иконки);
- app/src/main/AndroidManifest.xml - манифест с регистрацией активностей.

minSdk 24, targetSdk 34, compileSdk 34, языковой уровень Java 17.
