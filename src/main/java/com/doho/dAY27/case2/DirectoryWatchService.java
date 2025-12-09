package com.doho.dAY27.case2;



import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import static java.nio.file.StandardWatchEventKinds.*;

public class DirectoryWatchService {

    private final WatchService watchService;

    public DirectoryWatchService(Path rootPath) throws IOException {
        watchService = FileSystems.getDefault().newWatchService();
        registerAll(rootPath);  // Register root + all subfolders
    }

    // Recursively register all sub-directories
    @SuppressWarnings("unchecked")
	private void registerAll(final Path start) throws IOException {
        Files.walkFileTree(start, new SimpleFileVisitor() {
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                dir.register(watchService, ENTRY_CREATE, ENTRY_MODIFY, ENTRY_DELETE);
                System.out.println("Watching: " + dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    // Count number of entries (lines) in a file
    public static int countFileEntries(Path filePath) throws IOException {
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath.toFile()))) {
            while (reader.readLine() != null) {
                count++;
            }
        }

        return count;
    }

    // Start watching directory events
    public void startWatching() throws InterruptedException {
        System.out.println("\n--- Directory Watch Service Started ---\n");

        while (true) {
            WatchKey key = watchService.take(); // Wait for event

            for (WatchEvent<?> event : key.pollEvents()) {
                WatchEvent.Kind<?> kind = event.kind();

                Path dir = (Path) key.watchable();
                Path fullPath = dir.resolve((Path) event.context());

                System.out.println("Event: " + kind.name() + " → " + fullPath);

                // If new directory created → register it
                if (kind == ENTRY_CREATE && Files.isDirectory(fullPath)) {
                    try {
                        registerAll(fullPath);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                // If file changed → count lines
                if (kind == ENTRY_MODIFY && Files.isRegularFile(fullPath)) {
                    try {
                        int lines = countFileEntries(fullPath);
                        System.out.println("File Modified. Total Entries (lines): " + lines);
                    } catch (IOException e) {
                        System.out.println("Error reading file: " + fullPath);
                    }
                }
            }

            boolean valid = key.reset();
            if (!valid) break;
        }
    }

    // Main method
    public static void main(String[] args) throws Exception {
        Path directoryToWatch = Paths.get("DemoFolder");

        if (!Files.exists(directoryToWatch)) {
            Files.createDirectories(directoryToWatch);
            System.out.println("Created Directory: " + directoryToWatch);
        }

        DirectoryWatchService service = new DirectoryWatchService(directoryToWatch);
        service.startWatching();
    }
}

