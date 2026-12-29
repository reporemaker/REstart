package ch.remaker.restart.data

// Filenames
internal const val PREFS_FILENAME = "ch.remaker.restart.prefs"
internal const val PREFS_ONBOARDING_FILENAME = "ch.remaker.restart.prefs.onboarding"

// General
internal const val APP_VERSION = "APP_VERSION"
internal const val LOCK_ORIENTATION = "LOCK_ORIENTATION"
internal const val LOCK_ORIENTATION_PORTRAIT = "LOCK_ORIENTATION_PORTRAIT"
internal const val HAPTIC_FEEDBACK = "HAPTIC_FEEDBACK"
internal const val FIRST_OPEN = "FIRST_OPEN"
internal const val FIRST_SETTINGS_OPEN = "FIRST_SETTINGS_OPEN"
internal const val FORCE_COLORED_WALLPAPER = "FORCE_COLORED_WALLPAPER"

// What the colour wallpaper last set on this phone (see ColorWallpaper): the colour and the ids Android gave it
internal const val FORCED_WALLPAPER_COLOR = "FORCED_WALLPAPER_COLOR"
internal const val FORCED_WALLPAPER_SYSTEM_ID = "FORCED_WALLPAPER_SYSTEM_ID"
internal const val FORCED_WALLPAPER_LOCK_ID = "FORCED_WALLPAPER_LOCK_ID"

// Home & Drawer
internal const val HOME_APPS_NUM = "HOME_APPS_NUM"
internal const val AUTO_SHOW_KEYBOARD = "AUTO_SHOW_KEYBOARD"
internal const val AUTO_OPEN_APP = "AUTO_OPEN_APP"
internal const val OPEN_APP_ON_ENTER = "OPEN_APP_ON_ENTER"

// Recent Apps
internal const val RECENT_APPS_DISPLAYED = "RECENT_APPS_DISPLAYED"
internal const val ICON_RAINBOW_COLORS = "ICON_RAINBOW_COLORS"
internal const val RECENT_COUNTER = "RECENT_COUNTER"

// Filtering / Gestures
internal const val FILTER_STRENGTH = "FILTER_STRENGTH"
internal const val SHORT_SWIPE_THRESHOLD = "SHORT_SWIPE_THRESHOLD"
internal const val LONG_SWIPE_THRESHOLD = "LONG_SWIPE_THRESHOLD"
internal const val ENABLE_FILTER_STRENGTH = "ENABLE_FILTER_STRENGTH"
internal const val SMART_SEARCH = "SMART_SEARCH"
internal const val DRAWER_CATEGORIES = "DRAWER_CATEGORIES"
internal const val DRAWER_VIEW = "DRAWER_VIEW"
internal const val CLOCK_STYLE = "CLOCK_STYLE"
internal const val RING_PLACEMENT = "RING_PLACEMENT"
internal const val RING_SIZE = "RING_SIZE"
internal const val CLOCK_RULE = "CLOCK_RULE"
internal const val SWISS_SIDE_COLUMN = "SWISS_SIDE_COLUMN"
internal const val SWISS_WEIGHTS = "SWISS_WEIGHTS"
internal const val RING_INSIDE = "RING_INSIDE"
internal const val RING_SCALE = "RING_SCALE"
internal const val SEARCH_SCOPE = "SEARCH_SCOPE"
internal const val OPEN_DRAWER_CATEGORY = "OPEN_DRAWER_CATEGORY"
internal const val CATEGORY_SIZE_TEXT = "CATEGORY_SIZE_TEXT"
internal const val CATEGORY_COLOR = "CATEGORY_COLOR"
internal const val CATEGORY_UPPERCASE = "CATEGORY_UPPERCASE"
internal const val CATEGORY_SHOW_COUNT = "CATEGORY_SHOW_COUNT"
internal const val CUSTOM_CATEGORIES = "CUSTOM_CATEGORIES"
internal const val CATEGORY_ORDER = "CATEGORY_ORDER"
internal const val SEARCH_SPACING = "SEARCH_SPACING"
internal const val SEARCH_HEIGHT = "SEARCH_HEIGHT"

// Alignment / Layout
internal const val HOME_ALIGNMENT = "HOME_ALIGNMENT"
internal const val HOME_ALIGNMENT_BOTTOM = "HOME_ALIGNMENT_BOTTOM"
internal const val HOME_CLICK_AREA = "HOME_CLICK_AREA"
internal const val SHOW_PRIVATE_SPACES = "SHOW_PRIVATE_SPACES"
internal const val DRAWER_ALIGNMENT = "DRAWER_ALIGNMENT"
internal const val CLOCK_ALIGNMENT = "CLOCK_ALIGNMENT"
internal const val DATE_ALIGNMENT = "DATE_ALIGNMENT"
internal const val ALARM_ALIGNMENT = "ALARM_ALIGNMENT"

// Display / Status Bar / Navigation
internal const val SHOW_BACKGROUND = "SHOW_BACKGROUND"
internal const val STATUS_BAR = "STATUS_BAR"
internal const val NAVIGATION_BAR = "NAVIGATION_BAR"
internal const val SHOW_BATTERY = "SHOW_BATTERY"
internal const val SHOW_BATTERY_ICON = "SHOW_BATTERY_ICON"
internal const val SHOW_WEATHER = "SHOW_WEATHER"
internal const val GPS_LOCATION = "GPS_LOCATION"
internal const val SHOW_AZSIDEBAR = "SHOW_AZSIDEBAR"
internal const val SHOW_DATE = "SHOW_DATE"
internal const val SHOW_DAY_OF_YEAR = "SHOW_DAY_OF_YEAR"
internal const val HOME_LOCKED = "HOME_LOCKED"
internal const val SETTINGS_LOCKED = "SETTINGS_LOCKED"
internal const val HIDE_SEARCH_VIEW = "HIDE_SEARCH_VIEW"

// Notes / Messages
internal const val AUTO_EXPAND_NOTES = "AUTO_EXPAND_NOTES"
internal const val CLICK_EDIT_DELETE = "CLICK_EDIT_DELETE"

// Clock / Daily Word / Floating
internal const val SHOW_CLOCK = "SHOW_CLOCK"
internal const val SHOW_CLOCK_FORMAT = "SHOW_CLOCK_FORMAT"
internal const val NOTES_ON_HOME = "NOTES_ON_HOME"
internal const val SHOW_FLOATING = "SHOW_FLOATING"

// Icons
internal const val ICON_PACK_HOME = "ICON_PACK_HOME"
internal const val CUSTOM_ICON_PACK_HOME = "CUSTOM_ICON_PACK_HOME"
internal const val ICON_PACK_APP_LIST = "ICON_PACK_APP_LIST"
internal const val CUSTOM_ICON_PACK_APP_LIST = "CUSTOM_ICON_PACK_APP_LIST"

// Words / Search
internal const val SEARCH_START = "SEARCH_START"

// Gestures / App Shortcuts
internal const val SWIPE_UP_ACTION = "SWIPE_UP_ACTION"
internal const val SWIPE_DOWN_ACTION = "SWIPE_DOWN_ACTION"
internal const val SWIPE_RIGHT_ACTION = "SWIPE_RIGHT_ACTION"
internal const val SWIPE_LEFT_ACTION = "SWIPE_LEFT_ACTION"
internal const val LONG_SWIPE_UP_ACTION = "LONG_SWIPE_UP_ACTION"
internal const val LONG_SWIPE_DOWN_ACTION = "LONG_SWIPE_DOWN_ACTION"
internal const val LONG_SWIPE_RIGHT_ACTION = "LONG_SWIPE_RIGHT_ACTION"
internal const val LONG_SWIPE_LEFT_ACTION = "LONG_SWIPE_LEFT_ACTION"
internal const val CLICK_CLOCK_ACTION = "CLICK_CLOCK_ACTION"
internal const val CLICK_APP_USAGE_ACTION = "CLICK_APP_USAGE_ACTION"
internal const val CLICK_FLOATING_ACTION = "CLICK_FLOATING_ACTION"
internal const val CLICK_DATE_ACTION = "CLICK_DATE_ACTION"
internal const val DOUBLE_TAP_ACTION = "DOUBLE_TAP_ACTION"
internal const val LONG_PRESS_ACTION = "LONG_PRESS_ACTION"
internal const val SHAPE_CIRCLE_ACTION = "SHAPE_CIRCLE_ACTION"
internal const val SHAPE_SQUARE_ACTION = "SHAPE_SQUARE_ACTION"
internal const val SHAPE_TRIANGLE_ACTION = "SHAPE_TRIANGLE_ACTION"
internal const val GESTURES_MERGED = "GESTURES_MERGED"

// Hidden / Locked / Pinned Apps and Contacts
internal const val HIDDEN_APPS = "HIDDEN_APPS"
internal const val LOCKED_APPS = "LOCKED_APPS"
internal const val PINNED_APPS = "PINNED_APPS"
internal const val HIDDEN_CONTACTS = "HIDDEN_CONTACTS"
internal const val PINNED_CONTACTS = "PINNED_CONTACTS"

// Search / Fonts / App Info
internal const val LAUNCHER_FONT = "LAUNCHER_FONT"
internal const val APP_NAME = "APP_NAME"
internal const val APP_PACKAGE = "APP_PACKAGE"
internal const val APP_USER = "APP_USER"
internal const val APP_ACTIVITY = "APP_ACTIVITY"
internal const val APP_USAGE_STATS = "APP_USAGE_STATS"
internal const val APP_OPACITY = "APP_OPACITY"
internal const val APP_LANGUAGE = "APP_LANGUAGE"
internal const val APP_THEME = "APP_THEME"
internal const val TEMP_UNIT = "TEMP_UNIT"

// Short / Long Swipes
internal const val SHORT_SWIPE_UP = "SHORT_SWIPE_UP"
internal const val SHORT_SWIPE_DOWN = "SHORT_SWIPE_DOWN"
internal const val SHORT_SWIPE_LEFT = "SHORT_SWIPE_LEFT"
internal const val SHORT_SWIPE_RIGHT = "SHORT_SWIPE_RIGHT"
internal const val LONG_SWIPE_UP = "LONG_SWIPE_UP"
internal const val LONG_SWIPE_DOWN = "LONG_SWIPE_DOWN"
internal const val LONG_SWIPE_LEFT = "LONG_SWIPE_LEFT"
internal const val LONG_SWIPE_RIGHT = "LONG_SWIPE_RIGHT"

// Click / Double Tap Actions
internal const val CLICK_CLOCK = "CLICK_CLOCK"
internal const val CLICK_USAGE = "CLICK_USAGE"
internal const val CLICK_FLOATING = "CLICK_FLOATING"
internal const val CLICK_DATE = "CLICK_DATE"
internal const val DOUBLE_TAP = "DOUBLE_TAP"
internal const val LONG_PRESS = "LONG_PRESS"
internal const val SHAPE_CIRCLE = "SHAPE_CIRCLE"
internal const val SHAPE_SQUARE = "SHAPE_SQUARE"
internal const val SHAPE_TRIANGLE = "SHAPE_TRIANGLE"

// Text / Size
internal const val APP_SIZE_TEXT = "APP_SIZE_TEXT"
internal const val DATE_SIZE_TEXT = "DATE_SIZE_TEXT"
internal const val CLOCK_SIZE_TEXT = "CLOCK_SIZE_TEXT"
internal const val ALARM_SIZE_TEXT = "ALARM_SIZE_TEXT"
internal const val BATTERY_SIZE_TEXT = "BATTERY_SIZE_TEXT"
internal const val TEXT_SIZE_SETTINGS = "TEXT_SIZE_SETTINGS"
internal const val TEXT_PADDING_SIZE = "TEXT_PADDING_SIZE"

// Colors
internal const val BACKGROUND_COLOR = "BACKGROUND_COLOR"
internal const val APP_COLOR = "APP_COLOR"
internal const val DATE_COLOR = "DATE_COLOR"
internal const val ALARM_CLOCK_COLOR = "ALARM_CLOCK_COLOR"
internal const val CLOCK_COLOR = "CLOCK_COLOR"
internal const val BATTERY_COLOR = "BATTERY_COLOR"
internal const val SHORTCUT_ICONS_COLOR = "SHORTCUT_ICONS_COLOR"

// Notes / Bubbles
internal const val NOTES_BACKGROUND_COLOR = "NOTES_BACKGROUND_COLOR"
internal const val BUBBLE_BACKGROUND_COLOR = "BUBBLE_BACKGROUND_COLOR"
internal const val BUBBLE_MESSAGE_COLOR = "BUBBLE_MESSAGE_COLOR"
internal const val BUBBLE_TIMEDATE_COLOR = "BUBBLE_TIMEDATE_COLOR"
internal const val BUBBLE_CATEGORY_COLOR = "BUBBLE_CATEGORY_COLOR"
internal const val INPUT_MESSAGE_COLOR = "INPUT_MESSAGE_COLOR"
internal const val INPUT_MESSAGEHINT_COLOR = "INPUT_MESSAGEHINT_COLOR"

// Weather
internal const val WEATHER_LATITUDE = "WEATHER_LATITUDE"
internal const val WEATHER_LONGITUDE = "WEATHER_LONGITUDE"
internal const val WEATHER_LOCATION = "WEATHER_LOCATION"

// Notes / Messages
internal const val NOTES_MESSAGES = "NOTES_MESSAGES"
internal const val NOTES_CATEGORY = "NOTES_CATEGORY"
internal const val NOTES_PRIORITY = "NOTES_PRIORITY"

// Onboarding / Expert options
internal const val ONBOARDING_COMPLETED = "ONBOARDING_COMPLETED"
internal const val EXPERT_OPTIONS = "EXPERT_OPTIONS"

// Notes page (1.2.0) and the ids of deleted entries, so a restored backup does not bring them back
internal const val NOTES_ITEMS = "NOTES_ITEMS"
internal const val NOTES_CATEGORIES = "NOTES_CATEGORIES"
internal const val NOTES_DELETED = "NOTES_DELETED"

// Backup (1.3.0): what waits after a restore, and the automatic backup; state of this install only
internal const val PENDING_SHORTCUTS = "PENDING_SHORTCUTS"
internal const val PENDING_WIDGETS = "PENDING_WIDGETS"
internal const val RESTORE_SUMMARY = "RESTORE_SUMMARY"
internal const val AUTO_BACKUP_FOLDER = "AUTO_BACKUP_FOLDER"
internal const val AUTO_BACKUP_SECTIONS = "AUTO_BACKUP_SECTIONS"
internal const val AUTO_BACKUP_KEY = "AUTO_BACKUP_KEY"
internal const val AUTO_BACKUP_SALT = "AUTO_BACKUP_SALT"
internal const val AUTO_BACKUP_LAST = "AUTO_BACKUP_LAST"
internal const val AUTO_BACKUP_HASH = "AUTO_BACKUP_HASH"
internal const val AUTO_BACKUP_FAILED = "AUTO_BACKUP_FAILED"
