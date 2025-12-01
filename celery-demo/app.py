from flask import Flask, jsonify, request
import time

app = Flask(__name__)

@app.route("/")
def hello():
    time.sleep(1)
    return "Hello from Flask!"

@app.route("/tasks", methods=["POST"])
def create_task():
    task_type = request.json.get('type', 1)
    return jsonify({
        "task_id": f"task_{int(time.time())}",
        "type": task_type,
        "status": "created"
    })

@app.route("/tasks/<task_id>", methods=["GET"])
def get_task(task_id):
    return jsonify({
        "task_id": task_id,
        "status": "completed",
        "result": "Task executed successfully"
    })

if __name__ == "__main__":
    app.run(debug=True, port=5004)
