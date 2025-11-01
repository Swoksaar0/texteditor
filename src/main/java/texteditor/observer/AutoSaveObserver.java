    package texteditor.observer;

    public class AutoSaveObserver implements EditorObserver {
        private int changeCount = 0;
        private static final int AUTO_SAVE_THRESHOLD = 50;

        @Override
        public void onEditorEvent(EditorEvent event) {
            if (event.getType() == EventType.TEXT_CHANGED) {
                changeCount++;

                if (changeCount >= AUTO_SAVE_THRESHOLD) {
                    performAutoSave();
                    changeCount = 0;
                }
            } else if (event.getType() == EventType.DOCUMENT_SAVED) {
                changeCount = 0;
            }
        }

        private void performAutoSave() {
            System.out.println("Auto-save triggered at " + changeCount + " changes");
        }
    }