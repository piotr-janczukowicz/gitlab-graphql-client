package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAuditEventsStreamingInstanceHeaderSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"id\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAuditEventsStreamingInstanceHeaderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.id());
        values.add(selector.key());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventsStreamingInstanceHeaderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAuditEventsStreamingInstanceHeaderSelectorImpl::new,
                GitLabAuditEventsStreamingInstanceHeaderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x");
    }
}
