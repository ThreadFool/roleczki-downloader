# roleczki-downloader

A simple Java console app for downloading YouTube and Instagram videos using yt-dlp.

## Requirements

Java 11 or newer

yt-dlp installed via Homebrew:

```
brew install yt-dlp
```

## How to run

Compile the program:

```
cd src
javac VideoDownloader.java
```

Run with a YouTube or Instagram URL:

```
java VideoDownloader "https://www.youtube.com/watch?v=VIDEOID"
java VideoDownloader "https://www.instagram.com/p/POSTID/"
```

Downloaded files are saved to the `downloads` folder in the project root.

## Notes

Instagram private posts require cookies from a logged-in browser session. Pass them to yt-dlp by adding `--cookies-from-browser chrome` if needed.
