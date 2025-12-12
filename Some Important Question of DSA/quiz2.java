
// 🧩 Problem Statement

// You are implementing a message threading system.
// Given n messages, your task is to group them into chronological conversation threads.

// Each message has:

// a timestamp

// a replyTo index (which indicates which message it replies to)

// a message text

// You need to organize these messages into separate threads.

// Rules

// If a message has replyTo[i] = -1, it means this is a new thread’s parent message.

// If a message replies to another message (say replyTo[i] = j), then it belongs to the same thread as message j.

// Within each thread:

// The parent message appears first.

// All its replies follow, sorted by their timestamp.

// The threads themselves should be sorted among each other by the timestamp of their parent message, from oldest to newest.

// Input Example
// timestamp = [102, 104, 100, 103, 101]
// replyTo   = [-1, 0, -1, 2, 2]
// messageText = ["NewProjectUpdate", "GreatProgress", "MeetingAt3pm", "CanYouReschedule", "SoundGood"]

// Output
// [
//   ["MeetingAt3pm", "SoundGood", "CanYouReschedule"],
//   ["NewProjectUpdate", "GreatProgress"]
// ]


// Index	Message Text	Timestamp	replyTo	Meaning
// 0	NewProjectUpdate	102	-1	Parent (Thread 2)
// 1	GreatProgress	104	0	Reply to #0
// 2	MeetingAt3pm	100	-1	Parent (Thread 1)
// 3	CanYouReschedule	103	2	Reply to #2
// 4	SoundGood	101	2	Reply to #2

// ✅ Parent messages:

// Index 0 (replyTo = -1) → parent for Thread 2

// Index 2 (replyTo = -1) → parent for Thread 1

// ✅ Replies:

// 1 replies to 0

// 3, 4 reply to 2

// ✅ Thread 1 (parent = 2):

// Messages: [2, 4, 3]

// Sorted by timestamp → [100, 101, 103] → ["MeetingAt3pm", "SoundGood", "CanYouReschedule"]

// ✅ Thread 2 (parent = 0):

// Messages: [0, 1]

// Sorted by timestamp → [102, 104] → ["NewProjectUpdate", "GreatProgress"]

// ✅ Threads order:

// Based on parent timestamps: Thread1’s parent (100) < Thread2’s parent (102)

// Final output as above.

import java.util.*;

class quiz2 {
    public static List<List<String>> organizeMessageThreads(
            List<Integer> timestamp, List<Integer> replyTo, List<String> messageText) {
        
        int n = timestamp.size();
        
        // Step 1: Map each message to its replies
        Map<Integer, List<Integer>> threadMap = new HashMap<>();
        List<Integer> parentMessages = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            int parent = replyTo.get(i);
            if (parent == -1) {
                parentMessages.add(i); // this is a root (parent)
            } else {
                threadMap.putIfAbsent(parent, new ArrayList<>());
                threadMap.get(parent).add(i);
            }
        }

        // Step 2: Sort parent messages by their timestamp
        parentMessages.sort(Comparator.comparingInt(timestamp::get));

        List<List<String>> result = new ArrayList<>();

        // Step 3: For each parent, collect its thread (including replies)
        for (int parent : parentMessages) {
            List<Integer> threadMessages = new ArrayList<>();
            threadMessages.add(parent);

            // Collect replies (direct ones only per problem statement)
            if (threadMap.containsKey(parent)) {
                threadMessages.addAll(threadMap.get(parent));
            }

            // Sort thread messages by timestamp
            threadMessages.sort(Comparator.comparingInt(timestamp::get));

            // Add message texts to output
            List<String> threadTexts = new ArrayList<>();
            for (int idx : threadMessages) {
                threadTexts.add(messageText.get(idx));
            }

            result.add(threadTexts);
        }

        return result;
    }

    public static void main(String[] args) {
        List<Integer> timestamp = Arrays.asList(102, 104, 100, 103, 101);
        List<Integer> replyTo = Arrays.asList(-1, 0, -1, 2, 2);
        List<String> messageText = Arrays.asList("NewProjectUpdate", "GreatProgress", "MeetingAt3pm", "CanYouReschedule", "SoundGood");

        List<List<String>> output = organizeMessageThreads(timestamp, replyTo, messageText);
        System.out.println(output);
    }
}
