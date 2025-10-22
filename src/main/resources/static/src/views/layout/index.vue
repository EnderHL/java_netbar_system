<template>
  <div class="app-layout">
    <aside class="app-sidebar">
      <SidebarMenu />
    </aside>

    <main id="app-main">
      <div class="app-header">
        <HeaderBar />
      </div>
      <div class="app-content">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <keep-alive :include="keepAliveComponents">
              <component :is="Component" />
            </keep-alive>
          </transition>
        </router-view>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
// import { useRoute } from 'vue-router'
import SidebarMenu from './components/SidebarMenu.vue'
import HeaderBar from './components/HeaderBar.vue'

defineOptions({ name: 'AppLayout' })

// const route = useRoute()
const keepAliveComponents = ref(['Dashboard'])
</script>

<style lang="scss" scoped>
.app-layout {
  display: flex;
  width: 100%;
  min-height: 100vh;
  background: var(--el-bg-color);

  .app-sidebar {
    flex-shrink: 0;
    position: relative;
  }

  #app-main {
    display: flex;
    flex: 1;
    flex-direction: column;
    min-width: 0;
    height: 100vh;
    overflow: hidden;

    .app-header {
      position: sticky;
      top: 0;
      z-index: 200;
      flex-shrink: 0;
      width: 100%;
    }

    .app-content {
      flex: 1;
      overflow: auto;
      padding: 20px;

      & > .page-content {
        background: var(--el-bg-color-page);
        border-radius: 8px;
        padding: 20px;
        min-height: calc(100vh - 100px);
      }
    }
  }
}

// 页面切换动画
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>