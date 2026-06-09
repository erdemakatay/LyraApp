# LyraApp - Tipografi Sistemi

> Bu dosya LyraApp isimli uygulamanın yazı tipi (typography) yapısı için
> **tek doğruluk kaynağıdır** (single source of truth) ve
> doğrudan bir **Android Jetpack Compose** projesinde kullanılmak
> üzere düzenlenmiştir.

---

## 1. Temel Kurallar

* **Yalnızca Roboto Fontu:** Uygulama genelinde kullanılan tek yazı tipi ailesi **Roboto**'dur. 
* **Kod İmplementasyonu:** androidx.compose.material3.Typography nesnesi üzerinden gerçekleştirilmeli ve tüm tanımlamalar tek bir Type.kt dosyası altında toplanmalıdır.
---

## 2. Tipografi Tanımları

### Display 
* **DisplayLarge:** Roboto Regular (`FontWeight.Normal`), 57sp
* **DisplayMedium:** Roboto Regular (`FontWeight.Normal`), 45sp
* **DisplaySmall:** Roboto Regular (`FontWeight.Normal`), 36sp

### Headline
* **HeadlineLarge:** Roboto Regular (`FontWeight.Normal`), 32sp
* **HeadlineMedium:** Roboto Regular (`FontWeight.Normal`), 28sp
* **HeadlineSmall:** Roboto Regular (`FontWeight.Normal`), 24sp

### Title 
* **TitleLarge:** Roboto Regular (`FontWeight.Normal`), 22sp
* **TitleMedium:** Roboto Medium (`FontWeight.Medium`), 16sp
* **TitleSmall:** Roboto Medium (`FontWeight.Medium`), 14sp

### Body 
* **BodyLarge:** Roboto Regular (`FontWeight.Normal`), 16sp
* **BodyMedium:** Roboto Regular (`FontWeight.Normal`), 14sp
* **BodySmall:** Roboto Regular (`FontWeight.Normal`), 12sp

### Label 
* **LabelLarge:** Roboto Medium (`FontWeight.Medium`), 14sp
* **LabelMedium:** Roboto Medium (`FontWeight.Medium`), 12sp
* **LabelSmall:** Roboto Medium (`FontWeight.Medium`), 11sp

---


