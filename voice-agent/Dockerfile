FROM python:3.12-slim
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY agent.py voice_protocol.py voice_config.py .
RUN python agent.py download-files
ENV PYTHONUNBUFFERED=1
CMD ["python", "agent.py", "start"]
