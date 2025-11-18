<template>
  <div>
    <h1>Process Tracker</h1>
    <ProcessStatus :processId="id" />
  </div>
</template>

<script>
import ProcessStatus from "../components/ProcessStatus.vue";

export default {
  name: "Process",
  props: ["id"],
  components: { ProcessStatus }
};
</script>

<style scoped>
/* Add any specific styles if needed */
</style>
