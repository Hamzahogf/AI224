# these file is created by Dr.Karim Lounis

from threading import Thread, Semaphore
import time
import random

# Shared buffer and its maximum size
BUFFER_SIZE = 10
buffer = []
mutex = Semaphore(1)  # Mutex for buffer access
empty = Semaphore(BUFFER_SIZE)  # Tracks empty slots in the buffer
full = Semaphore(0)  # Tracks filled slots in the buffer

# Producer function
def producer(producer_id):
    rounds=1
    while rounds <= 5:
        item = produce()  # Produce an item
        empty.acquire()  # Wait for an empty slot in the buffer
        mutex.acquire()  # Lock the buffer for exclusive access
        place(item, buffer)  # Add the item to the buffer
        print(f"Producer {producer_id} (Round#{rounds}) produced item {item}. Buffer: {buffer}")
        mutex.release()  # Unlock the buffer
        full.release()  # Signal that a new item is available
        time.sleep(random.random())  # Simulate production time
        rounds = rounds + 1

# Consumer function
def consumer(consumer_id):
    rounds=1;
    while rounds <= 5:
        full.acquire()  # Wait for a filled slot in the buffer
        mutex.acquire()  # Lock the buffer for exclusive access
        item = take(buffer)  # Remove an item from the buffer
        print(f"Consumer {consumer_id} (Round#{rounds}) consumed item {item}. Buffer: {buffer}")
        mutex.release()  # Unlock the buffer
        empty.release()  # Signal that a slot is now empty
        consume(item)  # Process the consumed item
        time.sleep(random.random())  # Simulate consumption time
        rounds = rounds + 1
         
# Helper functions
def produce():
    return random.randint(1, 100)  # Generate a random item

def place(item, buffer):
    buffer.append(item)  # Add item to the buffer

def take(buffer):
    return buffer.pop(0)  # Remove and return the first item from the buffer

def consume(item):
    pass  # Process the item (e.g., print or store it)

# Create producer and consumer threads
NUM_PRODUCERS = 3
NUM_CONSUMERS = 3

producers = [Thread(target=producer, args=(i,)) for i in range(NUM_PRODUCERS)]
consumers = [Thread(target=consumer, args=(i,)) for i in range(NUM_CONSUMERS)]

# Start all threads
for p in producers:
    p.start()

for c in consumers:
    c.start()

# Join all threads (optional, for long-running programs)
for p in producers:
    p.join()

for c in consumers:
    c.join()

