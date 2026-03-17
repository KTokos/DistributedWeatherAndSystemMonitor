<?php
    $file = "../data/processed.txt";
    $content = file_exists($file) ? file_get_contents($file) : "No data yet.";
?>

<!DOCTYPE html>
<html lang="en">
<head><title>System Monitor</title></head>
<body>
    <h1>System Monitor Dashboard</h1>
    <div style="border: 1px solid #000; padding: 20px;">
        <p><strong>Latest Update:</strong><?php echo $content; ?></p>
    </div>
    <button onclick="location.reload()">Refresh Report</button>
</body>
</html>