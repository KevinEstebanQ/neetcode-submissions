class MinStack:
    stack: list
    min_num: int

    def __init__(self):
        self.stack: list = []
        self.mins: list = []

    def push(self, val: int) -> None:
        self.stack.append(val)
        if len(self.mins) == 0 or val <= self.mins[len(self.mins) - 1]:
            self.mins.append(val)

    def pop(self) -> None:
        val = self.stack.pop()
        if val == self.mins[len(self.mins) - 1]:
            self.mins.pop()

    def top(self) -> int:
        return self.stack[len(self.stack) - 1]

    def getMin(self) -> int:
        return self.mins[len(self.mins) - 1]
