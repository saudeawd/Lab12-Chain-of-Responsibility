from celery import Celery
import time

app = Celery('tasks',
             broker='redis://localhost:6379/0',
             backend='redis://localhost:6379/0')

@app.task
def add(x, y):
    time.sleep(2)
    return x + y

@app.task
def multiply(x, y):
    time.sleep(3)
    return x * y

@app.task
def long_running_task():
    time.sleep(10)
    return "Long task completed"
