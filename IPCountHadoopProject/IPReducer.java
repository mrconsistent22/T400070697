import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class IPReducer extends Reducer<Text, IntWritable, Text, IntWritable> {

    public void reduce(Text key, Iterable<IntWritable> values, Context context)
            throws IOException, InterruptedException {

        int sum = 0;

        // Add all counts
        for (IntWritable val : values) {
            sum += val.get();
        }

        // Output (IP, TotalCount)
        context.write(key, new IntWritable(sum));
    }
}
