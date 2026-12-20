package com.example.data.repository

import com.example.R
import com.example.data.model.CourseArtworkType
import com.example.data.model.CourseGalleryItem
import com.example.data.model.TechouseCourse

/**
 * Exact 4 completed Techouse courses synced from
 * https://smail-dz-12-youth-center-bechar.static.hf.space
 * displaying the real attached participant photos in a strictly read-only showcase gallery.
 */
object TechouseCoursesData {

    val courses: List<TechouseCourse> = listOf(
        TechouseCourse(
            id = "web_dev",
            titleAr = "دورة تطوير الويب",
            titleEn = "Web Development Course",
            dateRange = "2026-12-26",
            completedSummary = "صورة جماعية توثق مخرجات المشاركين في دورة تطوير الويب ضمن برامج Techouse Youth Space ببشار.",
            deliverables = listOf(
                "تدريب 20 شاباً",
                "إطلاق 12 موقعاً إلكترونياً كمشاريع نهائية",
                "تكريم أفضل مشروع"
            ),
            participantCountLabel = "20 شاباً • 12 موقعاً إلكترونياً",
            accentHex = 0xFF006B4F,
            galleryItems = listOf(
                CourseGalleryItem(
                    id = "web_1",
                    courseTitle = "دورة تطوير الويب",
                    caption = "صورة جماعية للمشاركين في دورة تطوير الويب",
                    detailNote = "تدريب 20 شاباً وإطلاق 12 موقعاً إلكترونياً كمشاريع نهائية وتكريم أفضل مشروع.",
                    dateLabel = "2026-12-26",
                    artworkType = CourseArtworkType.WEB_ARCHITECTURE,
                    photoRes = R.drawable.course_photo_web
                ),
                CourseGalleryItem(
                    id = "web_2",
                    courseTitle = "دورة تطوير الويب",
                    caption = "نماذج المواقع المتجاوبة المنجزة",
                    detailNote = "عرض المشاريع النهائية المصممة لخدمة المرافق الشبانية والجمعيات المحلية بولاية بشار.",
                    dateLabel = "2026-12-26",
                    artworkType = CourseArtworkType.WEB_RESPONSIVE
                )
            )
        ),
        TechouseCourse(
            id = "ai_course",
            titleAr = "دورة الذكاء الاصطناعي",
            titleEn = "Artificial Intelligence Course",
            dateRange = "2026-12-25",
            completedSummary = "توثيق مخرجات أعضاء دورة الذكاء الاصطناعي والنماذج الذكية المصغرة المنجزة خلال الدورة.",
            deliverables = listOf(
                "تدريب 18 شاباً على أساسيات الذكاء الاصطناعي",
                "بناء واختبار 10 مشاريع ذكية مصغرة",
                "تكريم أفضل نموذج أولي"
            ),
            participantCountLabel = "18 شاباً • 10 مشاريع ذكية",
            accentHex = 0xFF008963,
            galleryItems = listOf(
                CourseGalleryItem(
                    id = "ai_1",
                    courseTitle = "دورة الذكاء الاصطناعي",
                    caption = "أعضاء دورة الذكاء الاصطناعي والمشاريع الذكية",
                    detailNote = "تدريب 18 شاباً وبناء واختبار 10 مشاريع ذكية مصغرة وتكريم أفضل نموذج أولي.",
                    dateLabel = "2026-12-25",
                    artworkType = CourseArtworkType.AI_NEURAL_MAP,
                    photoRes = R.drawable.course_photo_ai
                ),
                CourseGalleryItem(
                    id = "ai_2",
                    courseTitle = "دورة الذكاء الاصطناعي",
                    caption = "مختبر تحليل البيانات والنماذج الذكية",
                    detailNote = "تطبيقات عملية في تصنيف البيانات والابتكار الرقمي ضمن مركز الترفيه العلمي ببشار.",
                    dateLabel = "2026-12-25",
                    artworkType = CourseArtworkType.AI_DATA_INSIGHTS
                )
            )
        ),
        TechouseCourse(
            id = "uiux_design",
            titleAr = "دورة تصميم واجهات المستخدم والجرافيك UI/UX",
            titleEn = "UI/UX & Graphic Design Course",
            dateRange = "2026-12-21",
            completedSummary = "معرض أعمال المشاركين في ورشة التصميم الجرافيكي وتصميم واجهات المستخدم باللغة العربية.",
            deliverables = listOf(
                "تدريب 12 شاباً على أدوات التصميم",
                "إنجاز 10 واجهات تطبيقات ومجموعات ملصقات",
                "تكريم أفضل هوية بصرية"
            ),
            participantCountLabel = "12 شاباً • 10 واجهات وهويات",
            accentHex = 0xFFD98E14,
            galleryItems = listOf(
                CourseGalleryItem(
                    id = "ui_1",
                    courseTitle = "دورة تصميم واجهات المستخدم والجرافيك UI/UX",
                    caption = "المشاركون في ورشة التصميم الجرافيكي و UI/UX",
                    detailNote = "تدريب 12 شاباً على أدوات التصميم وإنجاز 10 واجهات تطبيقات ومجموعات ملصقات.",
                    dateLabel = "2026-12-21",
                    artworkType = CourseArtworkType.UI_WIREFRAMES,
                    photoRes = R.drawable.course_photo_uiux
                ),
                CourseGalleryItem(
                    id = "ui_2",
                    courseTitle = "دورة تصميم واجهات المستخدم والجرافيك UI/UX",
                    caption = "الهوية البصرية ونظام الألوان",
                    detailNote = "تكريم أفضل هوية بصرية عربية متكاملة متوافقة مع الأجهزة المحمولة.",
                    dateLabel = "2026-12-21",
                    artworkType = CourseArtworkType.UI_DESIGN_SYSTEM
                )
            )
        ),
        TechouseCourse(
            id = "mobile_dev",
            titleAr = "دورة تطوير تطبيقات الهاتف المحمول",
            titleEn = "Mobile App Development Course",
            dateRange = "2026-12-19",
            completedSummary = "إنجازات أعضاء دورة تطوير تطبيقات الهاتف المحمول ومشاريع أندرويد و iOS التطبيقية.",
            deliverables = listOf(
                "تدريب 10 شباب على تطبيقات الموبايل",
                "بناء تطبيقات أندرويد و iOS كمشاريع نهائية",
                "تكريم أفضل تطبيق"
            ),
            participantCountLabel = "10 شباب • تطبيقات أندرويد و iOS",
            accentHex = 0xFF0A5C4B,
            galleryItems = listOf(
                CourseGalleryItem(
                    id = "mob_1",
                    courseTitle = "دورة تطوير تطبيقات الهاتف المحمول",
                    caption = "أعضاء دورة تطوير تطبيقات الهاتف المحمول",
                    detailNote = "تدريب 10 شباب وبناء تطبيقات أندرويد و iOS كمشاريع نهائية وتكريم أفضل تطبيق.",
                    dateLabel = "2026-12-19",
                    artworkType = CourseArtworkType.MOBILE_COMPOSE_UI,
                    photoRes = R.drawable.course_photo_mobile
                ),
                CourseGalleryItem(
                    id = "mob_2",
                    courseTitle = "دورة تطوير تطبيقات الهاتف المحمول",
                    caption = "واجهات وتطبيقات الهاتف المنجزة",
                    detailNote = "توثيق مرحلة استعراض النماذج النهائية وتجربتها على الهواتف الذكية.",
                    dateLabel = "2026-12-19",
                    artworkType = CourseArtworkType.MOBILE_APP_LAUNCH
                )
            )
        )
    )
}
