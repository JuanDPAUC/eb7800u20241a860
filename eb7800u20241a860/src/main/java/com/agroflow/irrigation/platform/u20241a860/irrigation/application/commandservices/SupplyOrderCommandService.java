package com.agroflow.irrigation.platform.u20241a860.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u20241a860.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.Result;

public interface SupplyOrderCommandService {
    Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command);
}
