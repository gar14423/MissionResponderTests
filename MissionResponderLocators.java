package util;

public class MissionResponderLocators {
    //XPATH Locators
    public static final String ENTERPRISE_URL_SUBMIT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.widget.Button";
    public static final String VIEWER_LOGON_ERROR = "//android.widget.TextView[@text=\"You do not have sufficient user level to access this application.\"]";
    public static final String NO_USERNAME_ENTERED_ERROR = "//android.widget.TextView[@text=\"A valid username is required.\"]";
    public static final String NO_PASSWORD_ENTERED_ERROR ="//android.widget.TextView[@text=\"A valid password is required.\"]";
    public static final String ENTERPRISE_LOGIN_BUTTON = "//android.widget.TextView[@text=\"Sign in with ArcGIS Enterprise\"]";
    public static final String PORTAL_SIGN_IN = "//android.widget.Button[@resource-id=\"signIn\"]";
    public static final String PORTAL_USERNAME = "//android.widget.EditText[@resource-id=\"user_username\"]";
    public static final String PORTAL_PASSWORD = "//android.widget.EditText[@resource-id=\"user_password\"]";
    public static final String PORTAL_CANCEL_BUTTON ="//android.widget.Button[@resource-id=\"cancel\"]";
    public static final String PORTAL_ENTER_URL_TEXT="//android.widget.TextView[@text=\"Enter your URL\"]";
    public static final String BACK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.widget.ImageView[1]";
    public static final String INVALID_LOGIN ="//android.widget.TextView[@resource-id=\"errMessage\"]";
    public static final String HOME_PAGE_SCREEN ="//android.widget.TextView[@text=\"Active Missions\"]";

    public static final String NON_POPULATED_MISSION_TILE = "//android.widget.TextView[@text=\"Confidence Test\"]";
    public static final String CHAT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[1]/android.view.View[2]";
    public static final String NO_CHATS_TO_DISPLAY = "//android.widget.TextView[@text=\"No chats to display\"]";
    public static final String ADD_CHAT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[2]/android.widget.Button";
    public static final String CREATE_CHAT_FIELD = "//android.widget.EditText";
    public static final String NEW_CHAT_MEMBER = "//android.widget.TextView[@text=\"Gis Professional Standard AllApps\"]";
    public static final String PRE_POPULATED_MISSION_TILE = "//android.widget.TextView[@text=\"PrePopulated Confidence Test\"]";
    public static final String CHAT_BOX = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.EditText";
    public static final String CREATOR_DEFAULT_CHAT = "//android.widget.TextView[@text=\"Creator Default\"]";
    public static final String CHAT_HEADER = "(//android.widget.TextView[@text=\"Creator Default\"])[3]";
    public static final String CHAT_DETAILS_SCREEN ="//android.widget.TextView[@text=\"Important Messages\"]";
    public static final String TASK_LIST_BUTTON ="//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.view.View[2]";
    public static final String ASSIGNED_TASK = "//android.widget.TextView[@text=\"Test 2\"]";
    public static final String CREATOR_DEFAULT_PILL = "//android.widget.TextView[@text=\"Creator Default\"]";
    public static final String CHAT_BOX_EDITABLE = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.EditText";
    public static final String FIRST_MESSAGE = "//android.widget.TextView[@text=\"Type your first message\"]";
    public static final String CHAT_MESSAGE = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View";
    public static final String NEW_CHAT_SCREEN = "//android.widget.TextView[@text=\"New Chat\"]";
    public static final String GIS_PROFESSIONAL_STANDARD_ALLAPPS = "//android.widget.TextView[@text=\"Gis Professional Standard AllApps\"]";
    public static final String REMOVE_GIS_PROF = "//android.widget.TextView[@text=\"Gis Professional Standard AllApps\"]";
    public static final String ADD_ATTACHMENT_CHAT = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]";
    public static final String ADD_IMAGE_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.ImageView[3]";
    public static final String TAKE_PHOTO_OPTION ="//android.widget.TextView[@text=\"Take Photo\"]";
    public static final String CHOOSE_PHOTO ="//android.widget.TextView[@text=\"Choose from gallery\"]";
    public static final String SEND_CHAT_BUTTON = "//android.widget.EditText/android.view.View[1]";
    public static final String ATTACHED_IMAGE ="//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView";
    public static final String IMAGE = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[1]";
    public static final String SELECT_IMAGE ="//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[6]/android.view.View[3]/android.widget.Button";
    public static final String TEST_TEXT ="(//android.widget.TextView[@text=\"test\"])[1]";
    public static final String TEST_IMAGE ="//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView";
    public static final String TEAM_CREATOR ="//android.widget.TextView[@text=\"creator\"]";
    public static final String TEAM_PLUS_ONE_CHAT_NAME ="//android.widget.TextView[@text=\"creator, Gis Professional Standard AllApps\"]";
    public static final String EDIT_STATUS_BUTTON ="//android.widget.ScrollView/android.view.View[3]";
    public static final String UPDATE_TASK_BUTTON ="//android.widget.Button ";
    public static final String COMPLETE_TASK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]";
    public static final String IN_PROGRESS_BUTTON ="//android.widget.ScrollView/android.view.View[1]";
    public static final String EXIT_TASK_UPDATE_SCREEN ="//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView";
    public static final String TASK ="//android.widget.TextView[@text=\"Assigned to Gis Professional Advanced AllApps\"]";
    public static final String TASK_TAB = "//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.view.View[2]";
    public static final String SUCCESSFUL_UPDATE_OK = "//android.widget.Button";
    public static final String IN_PROGRESS_STATUS = "//android.widget.TextView[@text=\"In Progress\"]";
    public static final String VIEW_ALL_TAB = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View";
    public static final String REPORT_CREATED ="(//android.widget.TextView[@text=\"Tactical Summary Report\"])[1]";
    public static final String REPORT_AUTHOR = "//android.widget.TextView[@text=\"Tactical Summary Report\"]";
    public static final String REPORT_TAB ="//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[3]/android.view.View[2]";
    public static final String BLANK_REPORT_TAB = "//android.widget.TextView[@text=\"No reports have been submitted\"]";
    public static final String CREATED_REPORT_OPEN ="//android.widget.TextView[@text=\"Use this report to submit essential information about events, observations or in completing task activities.\"]";
    public static final String IMAGE_ICON_1 = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[1]";
    public static final String IMAGE_AND_SKETCH_ICON_1 = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String IMAGE_ICON_2 = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String IMAGE_AND_SKETCH_ICON_2 = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String TEXT_ONLY_PREVIEW = "//android.widget.TextView[@text=\"Gis: test\"]";
    public static final String SKETCH_ONLY_PREVIEW = "//android.widget.TextView[@text=\"Creator: Sent a sketch\"]";
    public static final String SKETCH_ONLY_SYMBOL = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[5]";
    public static final String SKETCH_AND_TEXT_PREVIEW = "//android.widget.TextView[@text=\"Creator: Test\"]";
    public static final String SKETCH_AND_TEXT_SYMBOL = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View[1]/android.view.View[1]/android.view.View/android.view.View/android.widget.ImageView[6]";
    public static final String SKETCH_AND_IMAGE_PREVIEW = "//android.widget.TextView[@text=\"Field: Sent a sketch\"]";
    public static final String IMAGE_ONLY_PREVIEW = "//android.widget.TextView[@text=\"Field: Sent 1 photo\"]";
    public static final String TEXT_SKETCH_AND_IMAGE_PREVIEW = "//android.widget.TextView[@text=\"Field: Sent 1 photo\"]";
    public static final String IMAGE_AND_TEXT_PREVIEW = "//android.widget.TextView[@text=\"Field: Sent 1 photo\"]";
    public static final String CHAT_PREVIEW_SCREEN = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]";
    public static final String FIELD_WORKER_CHAT_TILE ="//android.widget.TextView[@text=\"Field Worker AllApps\"]";
    public static final String FIELD_WORKER2_CHAT_TILE = "//android.widget.TextView[@text=\"Field Worker Default\"]";
    public static final String GIS_STANDARD_CHAT_TILE = "//android.widget.TextView[@text=\"Gis Professional Standard Default\"]";
    public static final String MISSION_MANAGER_CHAT_TILE = "//android.widget.TextView[@text=\"Mission Manager1\"]";
    public static final String MISSION_MANAGER2_CHAT_TILE = "//android.widget.TextView[@text=\"Mission Manager2\"]";
    public static final String MISSION_MANAGER3_CHAT_TILE = "//android.widget.TextView[@text=\"Mission Manager3\"]";
    public static final String TRACK_VIEW_1_CHAT_TILE ="//android.widget.TextView[@text=\"Mission Responder4\"]";
    public static final String MISSION_MANAGER5_CHAT_TILE = "//android.widget.TextView[@text=\"Mission Manager5\"]";
    public static final String MISSION_MANAGER6_CHAT_TILE = "//android.widget.TextView[@text=\"Mission Manager6\"]";
    public static final String CHAT_SEARCH = "//android.widget.ScrollView/android.widget.EditText";
    public static final String DOWNLOAD_IMAGE_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[3]/android.widget.ImageView[2]";
    public static final String DOWNLOADED_IMAGE = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[3]/android.widget.ImageView";
    public static final String TASK_SCREEN = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]";
    public static final String GIS_PRO_ADV_TASK_NAME ="//android.widget.TextView[@text=\"Creator Default\"]";
    public static final String TASK_DATE_AND_TIME = "//android.widget.TextView[@text=\"Jul 21, 2025, 1:11 PM\"]";
    public static final String TASK_COORDINATES = "//android.widget.TextView[@text=\"34.058, -117.196\"]";
    public static final String OPEN_CHAT_BUTTON ="//android.widget.TextView[@text=\"Open Chat\"]";
    public static final String HALF_TASK_SCREEN = "//c1.w0/android.view.View/android.view.View/android.view.View/android.view.View[4]";
    public static final String USER_AVATAR = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View";
    public static final String SKETCH_CHAT_ROOM = "//android.widget.TextView[@text=\"Creator Default, Gis Professional Advanced AllApps, Gis Professional Advanced Default\"]";
    public static final String SKETCH_PILL = "//android.widget.TextView[@text=\"Sketch\"]";
    public static final String REPORT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[3]/android.view.View[2]";;
    public static final String REPORT_PAGE = "//android.widget.TextView[@text=\"Submit Reports\"]";
    public static final String DOWNLOADED_IMAGE_CHAT = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[3]/android.widget.ImageView";
    public static final String ATTACHED_IMAGE_SCROLLER = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]";
    public static final String ATTACHED_IMAGE_1 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[1]";
    public static final String ATTACHED_IMAGE_2 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[2]";
    public static final String ATTACHED_IMAGE_3 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[3]";
    public static final String ATTACHED_IMAGE_4 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[4]";
    public static final String ATTACHED_IMAGE_5 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[5]";
    public static final String ATTACHED_IMAGE_6 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[6]";
    public static final String ATTACHED_IMAGE_7 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[7]";
    public static final String ATTACHED_IMAGE_8 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[8]";
    public static final String ATTACHED_IMAGE_9 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[9]";
    public static final String ATTACHED_IMAGE_10 = "(//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"])[10]";
    public static final String APPROVE_SKETCH_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String SKETCH_BUTTON ="//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String FREEHAND_SKETCH_OPTION = "//android.widget.TextView[@text=\"Freehand draw\"]";
    public static final String MISSION_RESPONDER_4_CHAT ="//android.widget.TextView[@text=\"Mission Responder4\"]";
    public static final String SENT_CHOSEN_IMAGE = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView[1]";
    public static final String SENT_CAPTURED_IMAGE = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView[2]";
    public static final String ADD_POINT_SKETCH = "//android.widget.TextView[@text=\"Add a point\"]";
    public static final String CHOOSE_COLOR_POINT = "//android.widget.HorizontalScrollView/android.widget.ImageView[1]";
    public static final String ORANGE_COLOR_OPTION = "(//android.widget.ImageView[@content-desc=\"Choose a color\"])[2]";
    public static final String ORANGE_SKETCH_PILL = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView";
    public static final String CHOOSE_COLOR_FREEHAND = "//android.widget.HorizontalScrollView/android.widget.ImageView[3]";
    public static final String CHOOSE_COLOR_FREEHAND_ALT = "//android.widget.HorizontalScrollView/android.widget.ImageView[2]";
    public static final String SENT_SKETCH = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.view.View";
    public static final String SMART_SHAPE_BUTTON ="//android.widget.HorizontalScrollView/android.widget.ImageView[1]";
    public static final String SKETCH_ERASE = "//android.widget.HorizontalScrollView/android.widget.ImageView[4]";
    public static final String NOT_DELIVERED_ERROR = "//android.widget.TextView[@text=\"Not Delivered.\"]";
    public static final String ZOOM_TO_TASK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View/android.view.View/android.widget.ImageView[2]";
    public static final String EDIT_NOTE_REPORT = "//android.widget.ScrollView/android.widget.EditText[2]";
    public static final String EDIT_SUBJECT_REPORT = "//android.widget.ScrollView/android.widget.EditText[1]";
    public static final String SAVE_DRAFT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.Button";
    public static final String SET_REPORT_LOCATION = "//android.widget.ScrollView/android.widget.ImageView[6]";
    public static final String USE_DEVICE_LOCATION_OPTION = "//android.widget.TextView[@text=\"Use Device Location\"]";
    public static final String DEVICE_LOCATION  ="//android.widget.TextView[@text=\"37.422, -122.084\"]";
    public static final String UPDATE_SUCCESS = "//android.widget.TextView[@text=\"Task successfully updated.\"]";
    public static final String REPORT_SAVE_SUCCESS = "//android.widget.TextView[@text=\"Draft saved\"]";
    public static final String UPDATE_FAIL = "//android.widget.TextView[@text=\"You are currently not connected to the network. Task will be updated when connection is established\"]";
    public static final String TASK_2_CARD = "//android.widget.TextView[@text=\"Test 2\"]";
    public static final String UPDATE_DEVICE_LOCATION = "//android.widget.ScrollView/android.view.View[1]/android.widget.ImageView[2]";
    public static final String SET_POINT_LOCATION = "//android.widget.TextView[@text=\"Set a point\"]";
    public static final String DONE_BUTTON_SET_POINT = "//m1.h0/android.view.View/android.view.View/android.view.View[3]/android.widget.Button";
    public static final String SET_POINT_LOCATION_COORDINATES = "//android.widget.TextView[@text=\"37.422, -122.085\"]";
    public static final String TASK_3_CARD = "//android.widget.TextView[@text=\"TEST 3\"]";
    public static final String SUBMIT_REPORT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.Button";
    public static final String COMPLETED_TASK_OPTION ="//android.widget.TextView[@text=\"Completed\"]";
    public static final String EDIT_STATUS = "//android.widget.TextView[@text=\"Edit Status\"]";
    public static final String TASK_COMPLETE_OK_BUTTON = "//android.widget.TextView[@text=\"Okay\"]";
    public static final String TASK_BACK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView";
    public static final String ADD_REPORT_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView[4]";
    public static final String CANCEL_SET_LOCATION = "//m1.h0/android.view.View/android.view.View/android.view.View[2]/android.widget.Button";
    public static final String REPORT_USE_DEVICE_LOCATION = "//android.widget.TextView[@text=\"Use Device Location\"]";
    public static final String TACTICAL_SUMMARY_REPORT_CLICKED ="//android.widget.TextView[@text=\"Tactical Summary Report\"]";
    public static final String T_S_R_TAB = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View[1]";
    public static final String REPORT_SUBJECT = "//android.widget.ScrollView/android.widget.EditText[1]";
    public static final String VIEW_ALL_REPORTS = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View";
    public static final String NEW_REPORT = "(//android.widget.TextView[@text=\"now\"])";
    public static final String ADD_CUSTOM_REPORT = "//m1.h0/android.view.View/android.view.View/android.view.View[1]/android.view.View[4]/android.view.View/android.view.View[1]/android.view.View/android.widget.ImageView[2]";
    public static final String CUSTOM_REPORT_TEST_FIELD = "//android.widget.EditText";
    public static final String REMOVE_MISSION_MANAGER ="(//android.widget.TextView[@text=\"Mission Manager4\"])[1]";
    public static final String SKETCH_BACK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]";
    public static final String TRACK_VIEW_APPS_CHAT_TILE ="//android.widget.TextView[@text=\"Mission Responder4\"]";
    public static final String UPDATE_SUCCESS_BACK_BUTTON = "//m1.h0/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView";
    public static final String GIS_PRO_STANDARD_DEFAULT_CHAT_TILE = "//android.widget.TextView[@text=\"Gis Professional Standard Default\"]";
    public static final String DISCONNECTED = "//android.widget.TextView[@text=\"Disconnected\"]";




    //ID Locators
    public static final String DOWNLOADED_IMAGE_VIEWER = "com.google.android.apps.photos:id/video_player_controller_fragment_container";
    public static final String NETWORK_DONE_BUTTON ="com.android.systemui:id/done_button";
    public static final String USE_DEVICE_LOCATION = "com.esri.responder:id/location_selector_device_location_layout";
    public static final String SIGN_IN_DRAGDOWN = "com.android.chrome:id/drag_handlebar";
    public static final String ADD_PHOTOS_BUTTON = "com.google.android.providers.media.module:id/button_add";
    public static final String USE_DEVICE_LOCATION_ID = "com.esri.responder:id/location_selector_device_location_layout";









    //AccessibilityID Locators
    public static final String TAKE_PICTURE = "Shutter";
    public static final String ACCEPT_PICTURE = "Done";
    public static final String CELLULAR_DATA = "Mobile data";
    public static final String WIFI = "Wi‑Fi";




    //CLASS NAME Locators

    public static final String ENTERPRISE_URL_FIELD = "android.widget.EditText";
    public static final String TASK_NOTES_SECTION = "android.widget.EditText";
    public static final String REPORT_SUBMIT = "android.widget.Button";
    public static final String RETURN_TO_MISSION ="android.widget.Button";
    public static final String CHAT_SEARCH_SCROLLABLE = "android.widget.ScrollView";


}
