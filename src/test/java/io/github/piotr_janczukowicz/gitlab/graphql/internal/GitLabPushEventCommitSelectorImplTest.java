package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPushEventCommitSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":1" + "," + "\"from\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"to\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPushEventCommitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.from());
        values.add(selector.title());
        values.add(selector.to());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPushEventCommitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPushEventCommitSelectorImpl::new,
                GitLabPushEventCommitSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x", "x");
    }
}
