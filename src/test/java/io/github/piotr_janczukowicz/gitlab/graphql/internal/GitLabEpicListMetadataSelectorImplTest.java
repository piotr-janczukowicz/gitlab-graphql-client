package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicListMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"epicsCount\":1" + "," + "\"totalWeight\":1" + "}";

    private static List<Object> readWithArguments(final GitLabEpicListMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.epicsCount());
        values.add(selector.totalWeight());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicListMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEpicListMetadataSelectorImpl::new,
                GitLabEpicListMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
