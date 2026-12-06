package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpsertFlatUserCapPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"dailyCap\":1.5" + "," + "\"dailyCapEnabled\":true" + ","
                    + "\"errors\":[\"x\"]" + "," + "\"flatUserCap\":1.5" + "," + "\"flatUserCapEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabUpsertFlatUserCapPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.dailyCap());
        values.add(selector.dailyCapEnabled());
        values.add(selector.errors());
        values.add(selector.flatUserCap());
        values.add(selector.flatUserCapEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpsertFlatUserCapPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpsertFlatUserCapPayloadSelectorImpl::new,
                GitLabUpsertFlatUserCapPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1.5, true, List.of("x"), 1.5, true);
    }
}
