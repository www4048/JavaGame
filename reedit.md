# 代码改进清单

根据《代码要求.md》和《要求.md》的要求，以下是当前代码需要改进的地方：

---

## 一、神秘数值问题（代码要求 四-5）

**要求：** 不要使用神秘数值，在可能情况下使用final声明变量。

### 1.1 GamePanel.java 中的神秘数值

**问题代码（第71-72行）：**
```java
int shipStartX = GAME_WIDTH / 2 - 20;
int shipStartY = SEA_TOP_Y - 30;
```

**修改建议：** 将20和30定义为常量
```java
private static final int SHIP_WIDTH_OFFSET = 20;
private static final int SHIP_HEIGHT_OFFSET = 30;
// ...
int shipStartX = GAME_WIDTH / 2 - SHIP_WIDTH_OFFSET;
int shipStartY = SEA_TOP_Y - SHIP_HEIGHT_OFFSET;
```

### 1.2 Ship.java 中的神秘数值

**问题代码（第28行）：**
```java
this.speed = 5;
```

**修改建议：** 定义为常量
```java
private static final int DEFAULT_SPEED = 5;
// ...
this.speed = DEFAULT_SPEED;
```

### 1.3 Bomb.java 中的神秘数值

**问题代码（第26行）：**
```java
this.speed = 4;
```

**问题代码（第41-42行）：**
```java
width = 10;
height = 10;
```

**修改建议：** 定义为常量
```java
private static final int DEFAULT_SPEED = 4;
private static final int DEFAULT_WIDTH = 10;
private static final int DEFAULT_HEIGHT = 10;
```

### 1.4 Submarine.java 中的神秘数值

**问题代码（第43-44行）：**
```java
width = 30;
height = 20;
```

**问题代码（第47行）：**
```java
this.speed = 1 + random.nextInt(3);
```

**修改建议：** 定义为常量
```java
private static final int DEFAULT_WIDTH = 30;
private static final int DEFAULT_HEIGHT = 20;
private static final int MIN_SPEED = 1;
private static final int SPEED_RANGE = 3;
// ...
this.speed = MIN_SPEED + random.nextInt(SPEED_RANGE);
```

---

## 二、方法命名问题（代码要求 十一-2）

**要求：** 取名字时要使用语气强烈的动词加宾词的形式。

### 2.1 各类中的update()方法

**问题：** update() 只有动词，没有宾词

**修改建议：**
- Ship.java: update() 改为 updateAnimation()
- Submarine.java: update() 改为 updatePosition()
- Bomb.java: update() 改为 updatePosition()
- Explosion.java: update() 改为 updateAnimation()
- GamePanel.java: updateGameObjects() 已符合要求

### 2.2 各类中的draw()方法

**问题：** draw(Graphics g) 只有动词，没有宾词

**修改建议：**
- Ship.java: draw() 改为 drawShip() 或保持draw()（因为在自己的类中绘制自己）
- Submarine.java: draw() 改为 drawSubmarine() 或保持
- Bomb.java: draw() 改为 drawBomb() 或保持
- Explosion.java: draw() 改为 drawExplosion() 或保持

**注：** 由于这些方法是在各自类中绘制自身对象，使用draw()也是可以接受的面向对象实践。

---