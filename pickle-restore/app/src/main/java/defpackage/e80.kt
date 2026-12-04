package defpackage

/** Exact 72 app-renderer node kinds from e80.smali <clinit>, not faulty JADX duplicates. */
enum class e80(@JvmField val a: String) {
    AgentPage("agent_page"),
    AnchorFrame("anchor_frame"),
    ArArrow("ar_arrow"),
    ArcSpinner("arc_spinner"),
    AttachmentMenu("attachment_menu"),
    AudioSpectrum("audio_spectrum"),
    Avatar("avatar"),
    BlurFill("blur_fill"),
    BrowserLiveView("browser_live_view"),
    BubblesCalendar("bubbles_calendar"),
    Button("button"),
    CameraTile("camera_tile"),
    CardStrip("card_strip"),
    Carousel("carousel"),
    ChatAppReference("chat_app_reference"),
    ChatRoom("chat_room"),
    ChatSearchCalendar("chat_search_calendar"),
    ChipGroup("chip_group"),
    ChipGroupSet("chip_group_set"),
    ColorSliders("color_sliders"),
    DragDismiss("drag_dismiss"),
    EmbeddedScreen("embedded_screen"),
    EnergyGauge("energy_gauge"),
    Flow("flow"),
    Glyph("glyph"),
    Grid("grid"),
    HoldPull("hold_pull"),
    Image("image"),
    Jaum("jaum"),
    JellyButton("jelly_button"),
    LoadingPlaceholder("loading_placeholder"),
    LongPressMenu("long_press_menu"),
    MapThumbnail("map_thumbnail"),
    MiniMap("mini_map"),
    NestedNav("nested_nav"),
    PageDots("page_dots"),
    PlaceSearch("place_search"),
    Popover("popover"),
    ProgressSpinner("progress_spinner"),
    ProgressiveBlur("progressive_blur"),
    QrCode("qr_code"),
    RadiusMap("radius_map"),
    Screen("screen"),
    Scroll("scroll"),
    SegmentSwitcher("segment_switcher"),
    SegmentedPicker("segmented_picker"),
    Shape("shape"),
    ShimmerFill("shimmer_fill"),
    ShimmerText("shimmer_text"),
    Slider("slider"),
    Spacer("spacer"),
    SpeechGlow("speech_glow"),
    SpinnerRing("spinner_ring"),
    SpotlightScrim("spotlight_scrim"),
    Stack("stack"),
    Stage("stage"),
    SubagentFace("subagent_face"),
    SwipeActions("swipe_actions"),
    SystemCover("system_cover"),
    SystemMenu("system_menu"),
    SystemSheet("system_sheet"),
    TapMenu("tap_menu"),
    TapPulse("tap_pulse"),
    Tear("tear"),
    Text("text"),
    TextInput("text_input"),
    Toggle("toggle"),
    TypingDots("typing_dots"),
    VideoLoop("video_loop"),
    VideoSequence("video_sequence"),
    WidgetExecutor("widget_executor"),
    XpTrack("xp_track");

    companion object {
        @JvmField val c: LinkedHashMap<String,e80> = LinkedHashMap<String,e80>().apply {
            values().forEach { put(it.a,it) }
        }
        @JvmField val d: e80 = AgentPage
        @JvmField val e: e80 = AnchorFrame
        @JvmField val f: e80 = ArcSpinner
        @JvmField val g: e80 = AudioSpectrum
        @JvmField val X: e80 = Avatar
        @JvmField val Y: e80 = BlurFill
        @JvmField val Z: e80 = BrowserLiveView
        @JvmField val y1: e80 = BubblesCalendar
        @JvmField val z1: e80 = Button
        @JvmField val A1: e80 = CameraTile
        @JvmField val B1: e80 = Carousel
        @JvmField val C1: e80 = ChatAppReference
        @JvmField val D1: e80 = ChatRoom
        @JvmField val E1: e80 = ChatSearchCalendar
        @JvmField val F1: e80 = DragDismiss
        @JvmField val G1: e80 = EnergyGauge
        @JvmField val H1: e80 = Flow
        @JvmField val I1: e80 = Glyph
        @JvmField val J1: e80 = Grid
        @JvmField val K1: e80 = Image
        @JvmField val L1: e80 = LoadingPlaceholder
        @JvmField val M1: e80 = LongPressMenu
        @JvmField val N1: e80 = PageDots
        @JvmField val O1: e80 = PlaceSearch
        @JvmField val P1: e80 = ProgressSpinner
        @JvmField val Q1: e80 = ProgressiveBlur
        @JvmField val R1: e80 = QrCode
        @JvmField val S1: e80 = RadiusMap
        @JvmField val T1: e80 = Screen
        @JvmField val U1: e80 = Shape
        @JvmField val V1: e80 = ShimmerFill
        @JvmField val W1: e80 = ShimmerText
        @JvmField val X1: e80 = Spacer
        @JvmField val Y1: e80 = SpinnerRing
        @JvmField val Z1: e80 = Stack
        @JvmField val a2: e80 = SubagentFace
        @JvmField val b2: e80 = TapMenu
        @JvmField val c2: e80 = Text
        @JvmField val d2: e80 = Toggle
        @JvmField val e2: e80 = TypingDots
        @JvmField val f2: e80 = VideoSequence
        @JvmField val g2: e80 = WidgetExecutor
    }
}
