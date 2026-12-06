package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLabelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"archived\":true" + "," + "\"color\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"lockOnMerge\":true" + ","
            + "\"textColor\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabLabelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archived());
        values.add(selector.color());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.id());
        values.add(selector.lockOnMerge());
        values.add(selector.textColor());
        values.add(selector.title());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLabelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabLabelSelectorImpl::new, GitLabLabelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
