package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamStageItemsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"duration\":\"x\"" + "," + "\"durationInMilliseconds\":\"1\"" + ","
            + "\"endEventTimestamp\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"record\":{\"__typename\": \"Epic\", \"blocked\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamStageItemsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duration());
        values.add(selector.durationInMilliseconds());
        values.add(selector.endEventTimestamp());
        values.add(selector.record(child -> child.on(GitLabEpicSelector.class, GitLabEpicSelector::blocked)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageItemsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageItemsSelectorImpl::new,
                GitLabValueStreamStageItemsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", BigInteger.ONE, Instant.parse("2024-05-01T10:15:30Z"), true);
    }
}
