<template>
  <div class="process-container">
    <h2>Process: {{ processId }}</h2>
    <div class="progress-wrapper">
      <div class="progress-bar" :style="{ width: progress + '%' }"></div>
    </div>
    <p>Status: {{ status }}</p>
    <p>Progress: {{ progress }}%</p>
  </div>
</template>

<script>
export default {
  props: ["processId"],
  data() {
    return {
      status: "WAITING...",
      progress: 0,
      eventSource: null
    };
  },
  mounted() {
    this.eventSource = new EventSource(`/process/${this.processId}/stream`);

    this.eventSource.onmessage = (event) => {
      const data = JSON.parse(event.data);
      this.status = data.status;
      this.progress = data.progress;

      if (data.status === "COMPLETED") {
        this.eventSource.close();
      }
    };

    this.eventSource.onerror = (e) => {
      console.error("SSE error:", e);
    };
  },
  beforeUnmount() {
    if (this.eventSource) this.eventSource.close();
  }
};
</script>

<style scoped>
.progress-wrapper {
  width: 100%;
  height: 24px;
  background: #ddd;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 10px;
}
.progress-bar {
  height: 100%;
  background: #4caf50;
  transition: width 0.5s ease;
}
</style>

