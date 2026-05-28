def get_book_text():
    with open("books/frankenstein.txt") as f:
        file_contents = f.read()
    return file_contents    

def num_words():
    words = get_book_text()
    words_list = words.split()
    return len(words_list)


def main():
    print(f"Found {num_words()} total words")

main()