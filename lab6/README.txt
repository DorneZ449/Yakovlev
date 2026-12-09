Проект: ScreenRotation
Лабораторная работа No 6 ("Programming of mobile devices", часть IIIк)
========================================================================

Задание лабораторной работы: выполните программирование поворота двух экранов.

Что сделано:
- портретная разметка: res/layout/activity_main.xml (6 кнопок в
  LinearLayout, EditText, счетчик);
- альбомная разметка: res/layout-land/activity_main.xml (кнопки
  в TableLayout 3x2) - при повороте экрана все элементы доступны;
- данные (счетчик пассажиров и текст поля EditText) сохраняются
  при повороте через onSaveInstanceState() и восстанавливаются
  в onCreate() (метод onSaveInstanceState из п. 6.3 методички).

Как открыть проект:
1. Распакуйте архив целиком (например, в C:\AndroidLabs\).
2. В Android Studio: File -> Open -> выберите папку "ScreenRotation".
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
