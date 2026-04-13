import { Button, StyleSheet, View } from 'react-native';
import { getBatteryLevel } from 'react-native-my-battery-module';

async function testBattery() {
  try {
    const level = await getBatteryLevel();
    console.log('Battery level:', level);
  } catch (e) {
    console.error(e);
  }
}

export default function App() {
  return (
    <View style={styles.container}>
      <Button
        title="Test Battery"
        onPress={() => {
          testBattery();
        }}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});
